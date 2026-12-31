package com.eventhub.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class HealthTest {
@Test
    public void healthShouldReturnOkAndDbConnected(){
        Response resp=given().baseUri("https://api.eventhub.rahulshettyacademy.com/api").when().get("/health")
                .then().log().ifValidationFails().statusCode(200).body("status",equalTo("ok"))
                .body("dbStatus",equalTo("connected")).extract().response();

}
}