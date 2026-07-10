package com.labcorp.api.utils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class ApiHelper {
    public static Response sendPost(String url, Object body) {
        System.out.println("[API STATUS] Preparing POST request to: " + url);
        Response response = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post(url);
        System.out.println("[API STATUS] POST Status: " + response.getStatusCode());
        return response;
    }
}