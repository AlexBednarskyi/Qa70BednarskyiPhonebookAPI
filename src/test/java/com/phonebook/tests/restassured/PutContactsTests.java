package com.phonebook.tests.restassured;

import com.phonebook.dto.ContactDto;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class PutContactsTests extends TestBase {

    String id;

    @BeforeMethod
    public void precondition() {
        ContactDto contactDto = ContactDto.builder()
                .name("Alex")
                .lastName("Bednarskyi")
                .email("test" + System.currentTimeMillis() + "@gmail.com")
                .phone("1234567890")
                .address("Menden")
                .description("QA")
                .build();

        String message = given()
                .header(AUTHORIZATION, TOKEN)
                .body(contactDto)
                .contentType(ContentType.JSON)
                .when()
                .post("contacts")
                .then()
                .statusCode(200)
                .extract().path("message");

        id = message.split(": ")[1];
    }

    @Test
    public void updateContactSuccessTest() {
        ContactDto updated = ContactDto.builder()
                .id(id)
                .name("AlexUpdated")
                .lastName("Bednarskyi")
                .email("updated" + System.currentTimeMillis() + "@gmail.com")
                .phone("0987654321")
                .address("Berlin")
                .description("QA updated")
                .build();

        given()
                .header(AUTHORIZATION, TOKEN)
                .body(updated)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .statusCode(200)

                .body("message", containsString("updated"));
    }


    @Test
    public void updateContactUnauthorizedTest() {
        ContactDto updated = ContactDto.builder()
                .id(id)
                .name("NoAuth")
                .lastName("Test")
                .email("noauth" + System.currentTimeMillis() + "@gmail.com")
                .phone("1111111111")
                .address("NRW")
                .description("no token")
                .build();

        given()
                .body(updated)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .statusCode(403);
    }


    @Test
    public void updateContactWithWrongIdTest() {
        ContactDto updated = ContactDto.builder()
                .id("3b1a0024-922f-4cd7-9745-153e7a241788") // заведомо чужой/левый id
                .name("WrongId")
                .lastName("Test")
                .email("wrongid" + System.currentTimeMillis() + "@gmail.com")
                .phone("2222222222")
                .address("NRW")
                .description("wrong id")
                .build();

        given()
                .header(AUTHORIZATION, TOKEN)
                .body(updated)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .statusCode(400)
                .body("message", containsString("not found"));
    }

    @Test
    public void updateContactWithInvalidEmailTest() {
        ContactDto updated = ContactDto.builder()
                .id(id)
                .name("BadEmail")
                .lastName("Test")
                .email("bad_email") // специально неверный
                .phone("3333333333")
                .address("NRW")
                .description("invalid email")
                .build();

        given()
                .header(AUTHORIZATION, TOKEN)
                .body(updated)
                .contentType(ContentType.JSON)
                .when()
                .put("contacts")
                .then()
                .statusCode(400);
    }
}
