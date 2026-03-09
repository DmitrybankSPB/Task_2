package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetListOfUsersOrderApi {

    private final String GET_LIST_OF_ORDERS_PATH = "/api/orders";

    @Step ("Получение заказов авторизованного пользователя")
    public Response getListOfAuthorizationUser(String accessToken){

        Response response = given()
                .header ("Authorization", accessToken)
                .when()
                .get(GET_LIST_OF_ORDERS_PATH);

        return response;
    }

    @Step ("Проверяем получение списка заказов")
    public void checkGetListOfAuthorizationUser(Response response){

        response.then().assertThat().body("success", equalTo(true))
                .and().statusCode(200);
    }

    @Step ("Получение списка заказов неавторизованного пользователя")
    public Response getListOfNonAuthorizationUser(){

        Response response = given().when().get(GET_LIST_OF_ORDERS_PATH);

        return response;
    }

    @Step ("Проверяем ошибку при получении списка заказов неавторизованного пользователя")
    public void chekGetListOfNonAuthorizationUser(Response response){

        response.then().assertThat().body("message", equalTo("You should be authorised"))
                .and().statusCode(401);
    }
}
