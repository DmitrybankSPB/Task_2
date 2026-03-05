package tests;

import api.CreateOrderApi;
import api.CreateUserApi;
import api.IngredientsApi;
import api.LoginUserApi;
import io.restassured.response.Response;
import model.CreateOrder;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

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

        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());
        Response response = loginUserApi.loginUser(loginUser);
        accessToken = loginUserApi.getAccessToken(response);

        IngredientsApi ingredientsApi = new IngredientsApi();
        List<String> ingredients = ingredientsApi.getCorrectListOfIngredients();
        CreateOrder createOrder = new CreateOrder(ingredients);

        createOrderApi.createOrderWithAuthorization(response);

    }
}
