package com.eventhub.services;

import io.restassured.specification.RequestSpecification;

public abstract class AuthenticatedService extends BaseService {

    private final String token;

    protected AuthenticatedService(String token) {
        this.token = token;
    }

    @Override
    protected RequestSpecification request() {
        return super.request().header("Authorization", "Bearer " + token);
    }
}
