package com.eventhub.tests;

import com.eventhub.config.Config;
import com.eventhub.config.ConfigReader;
import com.eventhub.models.request.LoginRequest;
import com.eventhub.models.response.LoginResponse;
import com.eventhub.services.AuthService;
import com.eventhub.specs.RequestSpecs;
import com.eventhub.specs.ResponseSpecs;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {
    String email=System.getenv("EVENTHUB_EMAIL");
    String password=System.getenv("EVENTHUB_PASSWORD");

    @Test
    public void loginShouldSucceedWithValidCredentials(){
        LoginRequest loginRequest= new LoginRequest(email,password);
        AuthService authService = new AuthService();
        LoginResponse resp = authService.login(loginRequest).then().spec(ResponseSpecs.ok())
        .extract().as(LoginResponse.class);
        Assert.assertTrue(resp.getUser().getId()>0);
        Assert.assertEquals(resp.getUser().getEmail(),email);

    }
}
