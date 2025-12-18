package com.phonebook.tests.restassured;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetAllContactsRATests extends TestBase {

    @Test
    public void getAllContactsSuccessTests() {
        given()
                .header(AUTHORIZATION, TOKEN)
                .when()
                .get("contacts")
                .then()
                .statusCode(200);
    }
}
