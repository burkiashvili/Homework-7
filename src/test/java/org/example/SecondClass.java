package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class SecondClass {

    @Test
    public void createUserTest() {

        // GIVEN – request-ის კონფიგურაცია
        RestAssured.baseURI = "https://demoqa.com";

        String username = "testuser" + System.currentTimeMillis();
        String password = "TestPassword123!";

        String body = "{\n" +
                "  \"userName\": \"" + username + "\",\n" +
                "  \"password\": \"" + password + "\"\n" +
                "}";

        // WHEN – ვაკეთებთ POST მოთხოვნას
        var response =
                given()
                        .contentType(ContentType.JSON)
                        .body(body)
                        .when()
                        .post("/Account/v1/User")
                        .then()
                        // THEN – ვამოწმებთ სტატუსს და response-ს
                        .statusCode(201)
                        .body("userID", notNullValue())
                        .extract()
                        .response();

        System.out.println("Created userID = " + response.path("userID"));
    }
}
