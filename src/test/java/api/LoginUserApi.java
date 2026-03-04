package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.LoginUser;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class LoginUserApi {

    private final String LOGIN_PATH = "api/auth/login";

    @Step("Логин пользователя с email: {loginUser.email}")
    public Response loginUser(LoginUser loginUser){

        Response response = given()
                                .body(loginUser)
                .log().all()
                                .when()
                                .post(LOGIN_PATH);
        return response;
    }

    @Step ("Проверяем, что логин успешен (success: true и statusCode 200)")
    public void checkCorrectLogin(Response response){

        response.then().assertThat().body("success", equalTo(true))
                .and().statusCode(200);
    }

    @Step ("Логин пользователя с неверным логином")
    public void loginWithWrongEmail(Response response) {

        response.then().assertThat().body("message", equalTo("email or password are incorrect"))
                .and().statusCode(401);
    }

    @Step ("логин пользователя с неверным паролем")
    public void loginWithWrongPassword(Response response){

        response.then().assertThat().body("message", equalTo("email or password are incorrect"))
                .and().statusCode(401);
    }

    @Step ("Извлекаем accessToken")
    public String getAccessToken(Response response){
        String accessToken = response.then().assertThat().statusCode(200)
                .extract().body().path("accessToken");
        return accessToken;
    }
}
