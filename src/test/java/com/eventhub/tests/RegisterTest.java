package com.eventhub.tests;

import com.eventhub.models.request.LoginRequest;
import com.eventhub.models.request.RegisterRequest;
import com.eventhub.models.response.LoginResponse;
import com.eventhub.services.AuthService;
import com.eventhub.specs.ResponseSpecs;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest {

    String password = "password@123";
    AuthService authService = new AuthService();
    @Test
    public void registeredUserShouldBeAbleToLogin(){
        String email = "qa"+System.currentTimeMillis()+"@example.com";
        String password = "password@123";

        //Register user
        LoginResponse registered = authService.register(new RegisterRequest(email,password))
                .then().spec(ResponseSpecs.created()).extract().as(LoginResponse.class);
        //Login with registered user
        LoginResponse loggedIn = authService.login(new LoginRequest(email,password))
                .then().spec(ResponseSpecs.ok()).extract().as(LoginResponse.class);
        //chaining check, it's the same user
        Assert.assertEquals(registered.getUser().getEmail(),email);
        Assert.assertEquals(loggedIn.getUser().getEmail(),email);
        Assert.assertEquals(registered.getUser().getId(),loggedIn.getUser().getId());
    }
}