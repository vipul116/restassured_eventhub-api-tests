package com.eventhub.services;

import com.eventhub.models.request.LoginRequest;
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
}
