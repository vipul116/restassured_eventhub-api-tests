package com.eventhub.tests;

import com.eventhub.config.Config;
import com.eventhub.config.ConfigReader;
import com.eventhub.models.request.LoginRequest;
import com.eventhub.models.response.ErrorResponse;
import com.eventhub.models.response.LoginResponse;
import com.eventhub.services.AuthService;
import com.eventhub.specs.RequestSpecs;
import com.eventhub.specs.ResponseSpecs;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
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
    @DataProvider(name="invalidLogins")
    public Object[][] invalidLogins(){
        return new Object[][]{
            {email,"abc@123","Invalid email or password"},
            {"nobody@example.com",password,"Invalid email or password"}
        };
    }
    @Test(dataProvider="invalidLogins")
    public void loginShouldFailWithInvalidCredentials(String email,String password, String expectedError){
        LoginRequest loginRequest = new LoginRequest(email, password);
        AuthService authService = new AuthService();
        ErrorResponse resp = authService.login(loginRequest).then().statusCode(400)
                .extract().as(ErrorResponse.class);
        Assert.assertFalse(resp.isSuccess());
        Assert.assertEquals(resp.getError(),expectedError);

    }
}
