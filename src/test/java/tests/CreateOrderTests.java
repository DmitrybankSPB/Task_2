package tests;

import api.CreateOrderApi;
import api.CreateUserApi;
import api.IngredientsApi;
import api.LoginUserApi;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.CreateOrder;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.naming.spi.ResolveResult;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class CreateOrderTests extends BaseTest {

    CreateOrderApi createOrderApi = new CreateOrderApi();
    LoginUserApi loginUserApi = new LoginUserApi();
    CreateUserApi createUserApi = new CreateUserApi();
    private CreateUser createUser;
    private LoginUser loginUser;
    private String accessToken;

    @BeforeEach
    public void setUp(){

        createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response response = createUserApi.createUser(createUser);
        createUserApi.checkSuccessTrueAndCorrectStatusCode(response);
        accessToken = createUserApi.getAccessTokenOfUser(response);
    }

    @Test
    @DisplayName("Создание заказа с авторизацией")
    public void createOrderWithAuthorization(){

       /* loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());
        Response login = loginUserApi.loginUser(loginUser);
        accessToken = loginUserApi.getAccessToken(login);*/
        IngredientsApi ingredientsApi = new IngredientsApi();
        List<String> ingredients = ingredientsApi.getCorrectListOfIngredients();
        CreateOrder createOrder = new CreateOrder(ingredients);

        Response order = createOrderApi.createOrder(createOrder, accessToken);
        createOrderApi.createOrderWithAuthorization(order);

    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    public void creteOrderWithoutAuthorization(){

        IngredientsApi ingredientsApi = new IngredientsApi();
        List<String> ingredients = ingredientsApi.getCorrectListOfIngredients();
        CreateOrder createOrder = new CreateOrder(ingredients);

        Response order = createOrderApi.createOrderWithoutAuthorization(createOrder);
        createOrderApi.checkCreateOrderWithoutAuthorization(order);
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    public void createOrderWithoutIngredients() {

        List<String> ingredients = Collections.emptyList();
        CreateOrder createOrder = new CreateOrder(ingredients);

        Response order = createOrderApi.createOrder(createOrder, accessToken);
        createOrderApi.createOrderWithoutIngredients(order);
    }

    @Test
    @DisplayName("Создание заказа с неверным хэшем ингридиентов")
    public void createOrderWithWrongHashesOfIngredients(){

        List<String> ingredients = List.of ("23rgfdve84hfe8hfe", "hdfuerbfuwebhe3313", "dhfgwuffquiey34");
        CreateOrder createOrder = new CreateOrder(ingredients);

        Response order = createOrderApi.createOrder(createOrder, accessToken);
        createOrderApi.createOrderWithWrongHashOfIngredients(order);
    }

    @AfterEach
    void tearDown(){
        if (accessToken!=null){
            createUserApi.deleteUser(accessToken);
        }
    }
}
