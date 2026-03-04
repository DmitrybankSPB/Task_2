package tests;

import api.CreateUserApi;
import io.restassured.response.Response;
import model.CreateUser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

public class CreateUserTests extends BaseTest{

    private CreateUserApi createUserApi = new CreateUserApi();
    private String accessToken;

    @Test
    public void createNewUserAndCheckSuccess(){
        CreateUser createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response response = createUserApi.createUser(createUser);
        createUserApi.checkSuccessTrueAndCorrectStatusCode(response);
        accessToken = createUserApi.getAccessTokenOfUser(response);
    }

    @Test
    public void createUserWhoAlreadyExists(){
        CreateUser createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response firstResponse = createUserApi.createUser(createUser);
        createUserApi.checkSuccessTrueAndCorrectStatusCode(firstResponse);
        Response secondResponse = createUserApi.createUser(createUser);
        createUserApi.createAlreadyUsedEmailUser(secondResponse);
        accessToken = createUserApi.getAccessTokenOfUser(firstResponse);
    }

    @Test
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
