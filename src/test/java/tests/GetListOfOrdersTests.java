package tests;

import api.CreateUserApi;
import api.GetListOfUsersOrderApi;
import io.restassured.response.Response;
import model.CreateUser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

public class GetListOfOrdersTests {

    CreateUserApi createUserApi = new CreateUserApi();
    GetListOfUsersOrderApi getListOfUsersOrderApi = new GetListOfUsersOrderApi();
    CreateUser createUser;
    private String accessToken;

    @BeforeEach
    public void setUp(){

        createUser = new CreateUser("user" + UUID.randomUUID() +"@mail.ru", "password", "Zigmund");

        Response response = createUserApi.createUser(createUser);
        createUserApi.checkSuccessTrueAndCorrectStatusCode(response);
        accessToken = createUserApi.getAccessTokenOfUser(response);
    }

    @Test
    @DisplayName("Получение списка заказов авторизованного пользователя")
    public void getOrderListOfAuthorizationUser(){

        Response response = getListOfUsersOrderApi.getListOfAuthorizationUser(accessToken);
        getListOfUsersOrderApi.checkGetListOfAuthorizationUser(response);
    }

    @Test
    @DisplayName("Получение списка заказов неавторизованного пользователя")
    public void getOrderListOfNonAuthorizationUser(){

        Response response = getListOfUsersOrderApi.getListOfNonAuthorizationUser();
        getListOfUsersOrderApi.chekGetListOfNonAuthorizationUser(response);
    }

    @AfterEach
    public void tearDown(){
        if (accessToken!=null){
            createUserApi.deleteUser(accessToken);
        }
    }
}
