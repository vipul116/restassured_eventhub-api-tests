package com.eventhub.tests;

import com.eventhub.models.request.LoginRequest;
import com.eventhub.models.request.RegisterRequest;
import com.eventhub.models.response.ErrorResponse;
import com.eventhub.models.response.LoginResponse;
import com.eventhub.services.AuthService;
import com.eventhub.specs.ResponseSpecs;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {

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

    @Test
    public void registerShouldFailWithDuplicateEmail(){
        String email = "qa"+System.currentTimeMillis()+"@example.com";
        RegisterRequest request = new RegisterRequest(email, "password@1234");
        authService.register(request).then().spec(ResponseSpecs.created());
        ErrorResponse error = authService.register(request).then().statusCode(400)
                .extract().as(ErrorResponse.class);
        Assert.assertFalse(error.isSuccess());
        Assert.assertEquals(error.getError(),"Email already registered");

    }
}