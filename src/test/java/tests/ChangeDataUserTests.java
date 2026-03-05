package tests;

import api.ChangeUserDataApi;
import api.CreateUserApi;
import api.LoginUserApi;
import io.restassured.response.Response;
import model.ChangeUserData;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static io.restassured.RestAssured.given;

public class ChangeDataUserTests extends BaseTest {

    private ChangeUserDataApi changeUserDataApi = new ChangeUserDataApi();
    private LoginUserApi loginUserApi = new LoginUserApi();
    private CreateUserApi createUserApi = new CreateUserApi();
    private CreateUser createUser;
    private LoginUser loginUser;
    private String accessToken;

    @BeforeEach
    public void createAndLoginUser(){
        createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response response = createUserApi.createUser(createUser);
        createUserApi.checkSuccessTrueAndCorrectStatusCode(response);

        loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());
        Response response1 = loginUserApi.loginUser(loginUser);
        accessToken = loginUserApi.getAccessToken(response1);
    }

    @Test
    @DisplayName("Изменение данных авторизованного пользователя")
    public void changeDataOfAuthorizationUser(){
        String newName = "Freud";
        String newEmail = "user" + UUID.randomUUID() + "@yandex.ru";

        ChangeUserData changeUserData = new ChangeUserData(newEmail, newName);

        Response response2 = changeUserDataApi.changeDataOfAuthorizationUser(accessToken, changeUserData);
        changeUserDataApi.checkCorrectChangeData(response2);
    }

    @Test
    @DisplayName("Изменение данных неавторизованного пользователя")
    public void changeDataOfNotAuthorizationUser(){
        String newName = "Freud";
        String newEmail = "user" + UUID.randomUUID() + "yandex.ru";

        ChangeUserData changeUserData = new ChangeUserData(newEmail, newName);

        Response response3  = changeUserDataApi.changeDataNotAuthorizationUser(changeUserData);
        changeUserDataApi.checkIncorrectChangeUserData(response3);
    }

    @AfterEach
    void tearDown(){
        if (accessToken!=null){
            createUserApi.deleteUser(accessToken);
        }
    }
}
