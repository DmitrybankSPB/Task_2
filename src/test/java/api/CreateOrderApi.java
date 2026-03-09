package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.CreateOrder;

import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;


public class CreateOrderApi {

    private final String CREATE_ORDER_PATH = "/api/orders";

    @Step ("Создание заказа с авторизацией")
    public Response createOrder(CreateOrder createOrder, String accessToken){
        Response response = given()
                .header("Authorization", accessToken)
                .body(createOrder)
                .when()
                .post(CREATE_ORDER_PATH);
        return response;
    }

    @Step ("Создание заказа без авторизации")
    public Response createOrderWithoutAuthorization(CreateOrder createOrder){
        Response response = given()
                .body(createOrder)
                .when()
                .post(CREATE_ORDER_PATH);
        return response;
    }

    @Step("Проверка создания заказа с авторизацией")
    public void createOrderWithAuthorization(Response response){

        response.then().assertThat().body("order.number", notNullValue())
                .and().statusCode(200);

    }

    @Step("Проверка создания заказа без авторизации")
    public void checkCreateOrderWithoutAuthorization(Response response) {

        response.then().assertThat().body("order.number", notNullValue())
                .and().statusCode(200);
    }

    @Step ("Создание заказа без указания ингредиентов")
    public void createOrderWithoutIngredients(Response response){

        response.then().assertThat().body("message", equalTo("Ingredient ids must be provided"))
                .and().statusCode(400);
    }

    @Step ("Создание заказа с невалидным хэшем ингредиентов")
    public void createOrderWithWrongHashOfIngredients(Response response){

        response.then().assertThat().statusCode(500);

    }
}
