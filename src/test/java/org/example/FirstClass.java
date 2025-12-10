package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class FirstClass {

    @DataProvider(name = "isbnData")
    public Object[][] isbnData() {
        return new Object[][]{
                {"9781449331818"},
                {"9781449337711"},
                {"9781449365035"},
                {"9781491904244"}
        };
    }

    @Test(dataProvider = "isbnData")
    public void testGetBookByISBN(String isbn) {

        Response response = RestAssured
                .given()
                .baseUri("https://bookstore.toolsqa.com")
                .queryParam("ISBN", isbn)
                .when()
                .get("/BookStore/v1/Book")
                .then()
                .extract()
                .response();

        // სტატუს კოდი 200
        Assert.assertEquals(response.statusCode(), 200);

        // ვამოწმებთ რომ response-ში დაბრუნებული ISBN ემთხვევა გაგზავნილს
        String returnedIsbn = response.jsonPath().getString("isbn");
        Assert.assertEquals(returnedIsbn, isbn);
    }
}
