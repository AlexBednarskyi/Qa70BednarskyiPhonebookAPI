package com.phonebook.tests.restassured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;

import static io.restassured.RestAssured.given;

public class TestBase {

    public static final String AUTHORIZATION = "Authorization";
    public static String TOKEN;

    private static final String USERNAME = "mitycan38@gmail.com";
    private static final String PASSWORD = "Pp1234567!";

    @BeforeMethod
    public void init() {

        RestAssured.baseURI = "https://contactapp-telran-backend.herokuapp.com";
        RestAssured.basePath = "/v1";

        TOKEN = given()
                .contentType(ContentType.JSON)
                .body("{\"username\":\"" + USERNAME + "\",\"password\":\"" + PASSWORD + "\"}")
                .when()
                .post("/user/login/usernamepassword")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}
