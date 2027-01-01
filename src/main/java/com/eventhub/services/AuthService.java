package com.eventhub.services;

import com.eventhub.models.request.LoginRequest;
import com.eventhub.models.request.RegisterRequest;
import io.restassured.response.Response;

import java.security.Provider;

public class AuthService extends BaseService {
    @Override
    protected  String basePath(){
        return "/auth";
    }
    public Response login(LoginRequest loginRequest){
        return request().body(loginRequest).when().post("/login");
    }
   public Response register(RegisterRequest registerRequest){
        return request().body(registerRequest).when().post("/register");
   }
   public Response me(String token){
        return request().header("Authorization", "Bearer " + token)
                .when().get("/me");
   }
}
