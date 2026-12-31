package com.eventhub.services;

import com.eventhub.config.Config;
import com.eventhub.config.ConfigReader;
import com.eventhub.specs.RequestSpecs;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public abstract class BaseService {
    protected final Config config =new ConfigReader();
    protected abstract String basePath();
    protected RequestSpecification request(){
        return given().spec(RequestSpecs.base(config)).basePath(basePath());
    }
}
