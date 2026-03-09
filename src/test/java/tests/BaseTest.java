package tests;

import io.qameta.allure.junit5.AllureJunit5;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;

import static io.restassured.RestAssured.given;

@ExtendWith(AllureJunit5.class)
public class BaseTest {

@BeforeEach
    void setUp() {

    RestAssured.baseURI = "https://stellarburgers.education-services.ru/";
    RestAssured.requestSpecification = given()
            .baseUri(RestAssured.baseURI)
            .header("Content-type", "application/json");
}
}
