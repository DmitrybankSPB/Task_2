package tests;

import api.CreateUserApi;
import api.LoginUserApi;
import io.restassured.response.Response;
import model.CreateUser;
import model.LoginUser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.hamcrest.Matchers.equalTo;

public class LoginUserTests extends BaseTest{

    private LoginUserApi loginUserApi = new LoginUserApi();
    private CreateUserApi createUserApi = new CreateUserApi();
    private CreateUser createUser;
    private String accessToken;

    @BeforeEach
    public void createUser(){
        createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response response = createUserApi.createUser(createUser);
        response.then().assertThat().statusCode(200)
                .and().body("success", equalTo(true));
        accessToken = createUserApi.getAccessTokenOfUser(response);
    }

    @Test
    @DisplayName("Логин под существующим")
    public void loginUser(){
        LoginUser loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword());
        Response response = loginUserApi.loginUser(loginUser);
        loginUserApi.checkCorrectLogin(response);
        accessToken = loginUserApi.getAccessToken(response);
    }

    @Test
    @DisplayName("Логин пользователя с неверным логином")
    public void loginUserWithWrongEmail(){
        LoginUser loginUser = new LoginUser(createUser.getEmail() + "1", createUser.getPassword());
        Response response = loginUserApi.loginUser(loginUser);
        loginUserApi.loginWithWrongEmail(response);
    }

    @Test
    @DisplayName("Логин пользователя с неверным паролем")
    public void loginWithWrongPassword(){
        LoginUser loginUser = new LoginUser(createUser.getEmail(), createUser.getPassword() + "1");
        Response response = loginUserApi.loginUser(loginUser);
        loginUserApi.loginWithWrongPassword(response);
    }

    @AfterEach
    void tearDown(){
        if (accessToken!=null){
            createUserApi.deleteUser(accessToken);
        }
    }
}
