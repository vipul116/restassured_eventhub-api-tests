package com.eventhub.tests;

import com.eventhub.models.request.LoginRequest;
import com.eventhub.models.response.LoginResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LoginTest {
    String email=System.getenv("EVENTHUB_EMAIL");
    String password=System.getenv("EVENTHUB_PASSWORD");

    @Test
    public void loginShouldSucceedWithValidCredentials(){
        LoginRequest loginRequest= new LoginRequest(email,password);

        LoginResponse resp = given().baseUri("https://api.eventhub.rahulshettyacademy.com/api")
                .contentType("application/json").body(loginRequest).when().post("/auth/login")
                .then().statusCode(200).extract().as(LoginResponse.class);
        Assert.assertTrue(resp.isSuccess());
        Assert.assertTrue((resp.getToken()!=null && !resp.getToken().isEmpty()));
        Assert.assertTrue(resp.getUser().getId()>0);
        Assert.assertEquals(resp.getUser().getEmail(),email);

    }
}
