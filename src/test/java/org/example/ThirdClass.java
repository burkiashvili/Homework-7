package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ThirdClass {

    @Test
    public void createUserWithInvalidPasswordTest() {

        RestAssured.baseURI = "https://bookstore.demoqa.com";


        String requestBody = """
                {
                    "userName": "TestUser12345",
                    "password": "abc123"  
                }
                """;


        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/Account/v1/User")
                .then()
                .statusCode(400)
                .body("message", equalTo(
                        "Passwords must have at least one non alphanumeric character, " +
                                "one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), " +
                                "one special character and Password must be eight characters or longer."
                ));
    }
}
