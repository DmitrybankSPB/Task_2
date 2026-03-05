package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.ChangeUserData;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ChangeUserDataApi {

    private final String CHANGE_USER_PATH = "/api/auth/user";

    @Step ("Меняем e-mail авторизованного пользователя")
    public Response changeEmailCorrectUser(String accessToken, ChangeUserData changeUserData){

        Response response = given()
                .header("Autorization", accessToken)
                .body(changeUserData)
                .when()
                .patch(CHANGE_USER_PATH);

        return response;
    }

    @Step ("Проверяем корректность изменения e-mail")
    public void checkCorrectChangeEmail(Response response){

        response.then().assertThat().body("success", equalTo(true))
                .and().statusCode(200);
    }

    @Step ("меняем e-mail неавторизованного пользователя")
    public Response changeEmailNotAutorizationUser(ChangeUserData changeUserData){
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
