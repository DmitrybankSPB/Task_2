package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.ChangeUserData;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ChangeUserDataApi {

    private final String CHANGE_USER_PATH = "/api/auth/user";

    @Step ("Меняем данные авторизованного пользователя")
    public Response changeDataOfAuthorizationUser(String accessToken, ChangeUserData changeUserData){

        Response response = given()
                .header("Authorization", accessToken)
                .log().all()
                .body(changeUserData)
                .when()
                .patch(CHANGE_USER_PATH);

        return response;
    }

    @Step ("Проверяем корректность изменения данных")
    public void checkCorrectChangeData(Response response){

        response.then().assertThat().body("success", equalTo(true))
                .and().statusCode(200);
    }

    @Step ("меняем данные неавторизованного пользователя")
    public Response changeDataNotAuthorizationUser(ChangeUserData changeUserData){
        Response response = given()
                .body(changeUserData)
                .when()
                .patch(CHANGE_USER_PATH);
        return response;
    }

    @Step ("Проверяем, что получили ошибку (statusCode 401)")
    public void checkIncorrectChangeUserData(Response response){
        response.then().assertThat().body("message", equalTo("You should be authorised"))
                .and().statusCode(401);
    }
}
