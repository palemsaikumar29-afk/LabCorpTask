package com.labcorp.api.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import java.util.Map;

public class ApiValidationSteps {
    private Response response;

    @When("I perform a GET request to the Beeceptor endpoint {string}")
    public void get_request(String url) {
        System.out.println("\n--- STARTING GET REQUEST ---");
        response = RestAssured.get(url);
        System.out.println("Response Body: " + response.getBody().asString());
    }

    @Then("the response should include and validate fields such as path, ip, and all headers")
    public void validate_get_request() {
        response.then().statusCode(200)
                .body("path", notNullValue())
                .body("ip", notNullValue())
                .body("headers", notNullValue());
        System.out.println("--- GET VALIDATION PASSED ---\n");
    }

    @When("I perform a POST request with the order payload")
    public void perform_post_request() {
        System.out.println("\n--- STARTING POST REQUEST ---");
        Map<String, Object> payload = new HashMap<>();
        payload.put("order_id", "12345");
        payload.put("order_status", "processing");

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(payload)
                .post("https://echo.free.beeceptor.com/sample-request?author=beeceptor");
        
        System.out.println("Response Body: " + response.getBody().asString());
    }

    @Then("the order status should be {string}")
    public void validate_order_status(String status) {
        response.then().body("parsedBody.order_status", equalTo(status));
        System.out.println("--- POST VALIDATION PASSED: Status is " + status + " ---\n");
    }
}