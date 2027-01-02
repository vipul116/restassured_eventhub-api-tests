package com.eventhub.tests;

import com.eventhub.config.Config;
import com.eventhub.config.ConfigReader;
import com.eventhub.specs.ResponseSpecs;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class HealthTest extends BaseTest {
@Test(groups = "smoke")
    public void healthShouldReturnOkAndDbConnected(){
    Config config = new ConfigReader();
        Response resp=given().baseUri(config.baseUrl())
                .when().get("/health")
                .then().log().ifValidationFails().spec(ResponseSpecs.ok())
                .body("status",equalTo("ok"))
                .body("dbStatus",equalTo("connected")).extract().response();

}
}