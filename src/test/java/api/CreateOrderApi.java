package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.CreateOrder;

import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class CreateOrderApi {

    private final String CREATE_ORDER_PATH = "api/orders";

    @Step ("Создание заказа")
    public Response createOrder(CreateOrder createOrder, String accessToken){
        Response response = given()
                .header("Authorization", accessToken)
                .body(createOrder)
                .when()
                .post(CREATE_ORDER_PATH);
        return response;
    }

    @Step("Создание заказа с авторизацией")
    public void createOrderWithAuthorization(Response response){

        response.then().assertThat().body("owner.createdAt", notNullValue())
                .and().statusCode(200);

    }

    @Step("Создание заказа без авторизации")
    public void createOrderWithoutAuthorization(Response response) {

        IngredientsApi ingredientsApi = new IngredientsApi();
        List<String> ingredients = ingredientsApi.getCorrectListOfIngredients();
        CreateOrder createOrder = new CreateOrder (ingredients);

        response.then().assertThat().body("order.number", notNullValue())
                .and().statusCode(200);
    }

    @Step ("Создание заказа без указания ингредиентов")
    public void createOrderWithoutIngredients(Response response){

        List<String> ingredients = Collections.EMPTY_LIST;
        CreateOrder createOrder = new CreateOrder (ingredients);

        response.then().assertThat().body("message", equalTo("Ingredient ids must be provided"))
                .and().statusCode(400);
    }

    @Step ("Создание заказа с невалидным хэшем ингредиентов")
    public void createOrderWithWrongHashOfIngredients(Response response){


        List<String> ingredients = List.of ("23rgfdve84hfe8hfe", "hdfuerbfuwebhe3313", "dhfgwuffquiey34");
        CreateOrder createOrder = new CreateOrder(ingredients);

        response.then().assertThat().statusCode(500);

    }
}
