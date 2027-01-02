package com.eventhub.tests;

import com.eventhub.models.request.RegisterRequest;
import com.eventhub.models.response.LoginResponse;
import com.eventhub.models.response.MeResponse;
import com.eventhub.services.AuthService;
import com.eventhub.specs.ResponseSpecs;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CurrentUserTest extends BaseTest {
    AuthService authService = new AuthService();

    @Test
    public void currentUserShouldMatchRegisteredUser(){
        String email = "qa_" + System.currentTimeMillis() + "@example.com";

        LoginResponse registered = authService.register(new RegisterRequest(email,"password@12345"))
                .then().spec(ResponseSpecs.created()).extract().as(LoginResponse.class);
        MeResponse meResponse = authService.me(registered.getToken()).then().spec(ResponseSpecs.ok())
                .extract().as(MeResponse.class);

        Assert.assertTrue(meResponse.isSuccess());
        Assert.assertEquals(meResponse.getUser().getEmail(), email);
        Assert.assertEquals(meResponse.getUser().getUserId(), registered.getUser().getId());
    }
}
