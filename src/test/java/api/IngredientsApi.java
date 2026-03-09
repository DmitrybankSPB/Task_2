package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.List;
import java.util.Random;

import static io.restassured.RestAssured.given;

public class IngredientsApi {

    private final String INGREDIENT_PATH = "/api/ingredients";

    @Step("Получаем список ингредиентов")
    public Response getIngredientsData(){

        Response response = given()
                .when()
                .get(INGREDIENT_PATH);
        return response;
    }

    @Step ("Получаем список случайных ингредиентов")
    public List<String> getCorrectListOfIngredients() {
        Response response = getIngredientsData();

        List<String> buns = response.then()
                .statusCode(200)
                .extract()
                .path("data.findAll {it.type == 'bun'}._id");

        List<String> fillings = response.then()
                .extract()
                .path("data.findAll {it.type != 'bun'}._id");

        Random random = new Random();

        String bun = buns.get(random.nextInt(buns.size()));
        String filling = fillings.get(random.nextInt(fillings.size()));

        return List.of(
                bun,
                filling,
                bun
        );
    }
}


