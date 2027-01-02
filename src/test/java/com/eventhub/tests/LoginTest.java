package com.eventhub.tests;

import com.eventhub.config.Config;
import com.eventhub.config.ConfigReader;
import com.eventhub.models.request.LoginRequest;
import com.eventhub.models.request.RegisterRequest;
import com.eventhub.models.response.ErrorResponse;
import com.eventhub.models.response.LoginResponse;
import com.eventhub.services.AuthService;
import com.eventhub.specs.RequestSpecs;
import com.eventhub.specs.ResponseSpecs;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class LoginTest extends BaseTest {
    private String email;
    private String password;

    @BeforeClass(alwaysRun = true)
    public void createUser() {
        email = "qa_" + System.currentTimeMillis() + "@example.com";
        password = "Test@12345";   // throwaway test user

        new AuthService()
                .register(new RegisterRequest(email, password))
                .then().spec(ResponseSpecs.created());
    }

    @Test(groups = "smoke")
    public void loginShouldSucceedWithValidCredentials(){
        LoginRequest loginRequest= new LoginRequest(email,password);
        AuthService authService = new AuthService();
        LoginResponse resp = authService.login(loginRequest).then().spec(ResponseSpecs.ok())
                .body(matchesJsonSchemaInClasspath("schemas/login-schema.json"))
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
    @Test
    public void loginShouldFailWithEmptyFields(){
        LoginRequest loginRequest = new LoginRequest("","");
        AuthService authService = new AuthService();
        ErrorResponse resp = authService.login(loginRequest).then().statusCode(400)
                .extract().as(ErrorResponse.class);
        Assert.assertEquals(resp.getError(),"Validation failed");
        Assert.assertEquals(resp.getDetails().size(),2);
        Assert.assertEquals(resp.getDetails().get(0).getMessage(),"A valid email is required");
        Assert.assertEquals(resp.getDetails().get(1).getMessage(),"Password must be at least 6 characters");
    }
}
