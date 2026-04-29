package com.automation.api.tests;

import com.automation.framework.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

/**
 * API Tests for Simple Books API
 * API Documentation: https://github.com/vdespa/introduction-to-postman-course/blob/main/simple-books-api.md
 */
public class SimpleBooksAPITest {

    private static final String BASE_URL = "https://simple-books-api.glitch.me";
    private String authToken;
    private int bookId;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test(priority = 1)
    public void testGetStatus() {
        Response response = given()
                .get("/status")
                .then()
                .statusCode(200)
                .body("status", equalTo("OK"))
                .extract()
                .response();

        System.out.println("Status Test - Response: " + response.asString());
        Assert.assertEquals(response.getStatusCode(), 200, "Status endpoint returned unexpected status code");
    }

    @Test(priority = 2)
    public void testGetBooks() {
        Response response = given()
                .param("type", "fiction")
                .get("/books")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .extract()
                .response();

        System.out.println("Get Books Test - Response: " + response.asString());
        
        // Extract first book ID for later use
        bookId = response.jsonPath().getInt("[0].id");
        Assert.assertTrue(bookId > 0, "Book ID should be greater than 0");
    }

    @Test(priority = 3)
    public void testGetBookById() {
        Response response = given()
                .pathParam("bookId", bookId)
                .get("/books/{bookId}")
                .then()
                .statusCode(200)
                .body("id", equalTo(bookId))
                .extract()
                .response();

        System.out.println("Get Book By ID Test - Response: " + response.asString());
        Assert.assertNotNull(response.jsonPath().getString("title"), "Book title should not be null");
    }

    @Test(priority = 4)
    public void testRegisterUser() {
        String requestBody = "{\n" +
                "  \"clientName\": \"Postman\",\n" +
                "  \"clientEmail\": \"postman@example.com\"\n" +
                "}";

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .post("/register")
                .then()
                .statusCode(201)
                .body("accessToken", notNullValue())
                .extract()
                .response();

        System.out.println("Register User Test - Response: " + response.asString());
        
        authToken = response.jsonPath().getString("accessToken");
        Assert.assertNotNull(authToken, "Access token should not be null");
    }

    @Test(priority = 5, dependsOnMethods = "testRegisterUser")
    public void testSubmitOrder() {
        String requestBody = "{\n" +
                "  \"bookId\": " + bookId + ",\n" +
                "  \"customerName\": \"John Doe\"\n" +
                "}";

        Response response = given()
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + authToken)
                .body(requestBody)
                .post("/orders")
                .then()
                .statusCode(201)
                .body("orderId", notNullValue())
                .extract()
                .response();

        System.out.println("Submit Order Test - Response: " + response.asString());
        Assert.assertNotNull(response.jsonPath().getString("orderId"), "Order ID should not be null");
    }

    @Test(priority = 6, dependsOnMethods = "testRegisterUser")
    public void testGetOrders() {
        Response response = given()
                .header("Authorization", "Bearer " + authToken)
                .get("/orders")
                .then()
                .statusCode(200)
                .extract()
                .response();

        System.out.println("Get Orders Test - Response: " + response.asString());
        Assert.assertNotNull(response.jsonPath().getList(""), "Orders list should not be null");
    }

    @Test(priority = 7, dependsOnMethods = {"testGetOrders", "testSubmitOrder"})
    public void testUpdateOrder() {
        // First get an order to update
        Response getResponse = given()
                .header("Authorization", "Bearer " + authToken)
                .get("/orders")
                .then()
                .statusCode(200)
                .extract()
                .response();

        String orderId = getResponse.jsonPath().getString("[0].id");

        if (orderId != null) {
            String updateBody = "{\n" +
                    "  \"customerName\": \"Jane Doe\"\n" +
                    "}";

            Response updateResponse = given()
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + authToken)
                    .body(updateBody)
                    .patch("/orders/" + orderId)
                    .then()
                    .statusCode(204)
                    .extract()
                    .response();

            System.out.println("Update Order Test - Status Code: " + updateResponse.getStatusCode());
            Assert.assertEquals(updateResponse.getStatusCode(), 204, "Order update should return 204");
        }
    }

    @Test(priority = 8, dependsOnMethods = {"testGetOrders", "testSubmitOrder"})
    public void testDeleteOrder() {
        // First get an order to delete
        Response getResponse = given()
                .header("Authorization", "Bearer " + authToken)
                .get("/orders")
                .then()
                .statusCode(200)
                .extract()
                .response();

        String orderId = getResponse.jsonPath().getString("[0].id");

        if (orderId != null) {
            Response deleteResponse = given()
                    .header("Authorization", "Bearer " + authToken)
                    .delete("/orders/" + orderId)
                    .then()
                    .statusCode(204)
                    .extract()
                    .response();

            System.out.println("Delete Order Test - Status Code: " + deleteResponse.getStatusCode());
            Assert.assertEquals(deleteResponse.getStatusCode(), 204, "Order deletion should return 204");
        }
    }
}
