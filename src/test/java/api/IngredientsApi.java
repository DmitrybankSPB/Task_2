package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.List;
import java.util.Random;

import static io.restassured.RestAssured.given;

public class IngredientsApi {

    private final String INGREDIENT_PATH = "api/ingredients";

    @Step("Получаем список ингредиентов")
    public Response getIngredientsData(){

        Response response = given()
                .when()
                .get(INGREDIENT_PATH);
        return response;
    }

    @Step ("Получаем случайный ингредиент с типом bun")
    public String getRandomBunHash(Response response){

        List<String> buns = response.then()
                .statusCode(200)
                .extract()
                .path("data.findAll {it.type = 'bun'}._id");

        return buns.get(new Random().nextInt(buns.size()));
    }

    @Step ("Получаем случайный ингредиент")
    public String getRandomFillings(Response response){

        List <String> fillings = response.then().statusCode(200)
                .extract()
                .path("data.findAll {it.type != 'bun'}._id");

        return fillings.get(new Random().nextInt(fillings.size()));
    }


}
