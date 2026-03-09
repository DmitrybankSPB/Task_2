package tests;

import api.CreateUserApi;
import io.restassured.response.Response;
import model.CreateUser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

public class CreateUserTests extends BaseTest{

    private CreateUserApi createUserApi = new CreateUserApi();
    private String accessToken;

    @Test
    @DisplayName("Создание уникальное пользователя")
    public void createNewUserAndCheckSuccess(){
        CreateUser createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response response = createUserApi.createUser(createUser);
        createUserApi.checkSuccessTrueAndCorrectStatusCode(response);
        accessToken = createUserApi.getAccessTokenOfUser(response);
    }

    @Test
    @DisplayName("Создание пользователя, ранее зарегистрированного")
    public void createUserWhoAlreadyExists(){
        CreateUser createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response firstResponse = createUserApi.createUser(createUser);
        createUserApi.checkSuccessTrueAndCorrectStatusCode(firstResponse);
        Response secondResponse = createUserApi.createUser(createUser);
        createUserApi.createAlreadyUsedEmailUser(secondResponse);
        accessToken = createUserApi.getAccessTokenOfUser(firstResponse);
    }

    @Test
    @DisplayName("Создание пользователя  без заполнения поля email")
    public void createUserWithoutEmail() {
        CreateUser createUser = new CreateUser("", "password", "Zigmund");

        Response response = createUserApi.createUser(createUser);
        createUserApi.createUserWithoutEmail(response);
    }

    @AfterEach
    public void tearDown(){
        if (accessToken!=null)
        {
            createUserApi.deleteUser(accessToken);
        }
    }
}
