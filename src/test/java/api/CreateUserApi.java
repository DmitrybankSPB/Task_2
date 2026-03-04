package api;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import model.CreateUser;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserApi {

    private final String CREATE_USER_PATH = "api/auth/register";
    private final String DELETE_USER = "api/auth/user";

    @Step ("Создание пользователя")
    public Response createUser (CreateUser createUser){
        Allure.parameter("email", createUser.getEmail());

        Response response = given()
                .body(createUser)
                .when()
                .post(CREATE_USER_PATH);
        return response;
    }

    @Step ("Проверка создания пользователя (success: true) и статус код (200)")
    public void checkSuccessTrueAndCorrectStatusCode(Response response){
        response.then().assertThat().body("success", equalTo(true))
                .and().statusCode(200);
    }

    @Step ("Создаем полователя с существующим e-mail. Проверяем message и statusCode 403")
    public void createAlreadyUsedEmailUser(Response response){
        response.then().assertThat().body("message", equalTo("User already exists"))
                .and().statusCode(403);
    }

    @Step ("Создаем пользователя без заполнения e-mail, проверяем message и statusCode 403")
    public void createUserWithoutEmail (Response response){
        response.then().assertThat().body("message", equalTo("Email, password and name are required fields"))
                .and().statusCode(403);
    }

    @Step ("Получение accessToken пользователя")
    public String getAccessTokenOfUser(Response response){
        String accessToken = response.then().statusCode(200)
                .extract().body().path("accessToken");
        return accessToken;
    }

    @Step ("Удаление пользователя по accessToken")
    public Response deleteUser(String accessToken){
        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(DELETE_USER);
    }
}
