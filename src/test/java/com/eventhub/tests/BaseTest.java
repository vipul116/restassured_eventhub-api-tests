package com.eventhub.tests;

import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)
public class BaseTest {

    @BeforeSuite(alwaysRun = true)
    public void setUpLogging() {
        // hide the token in logs
        RestAssured.config = RestAssured.config()
                .logConfig(LogConfig.logConfig().blacklistHeader("Authorization"));
        // print request and response only when a check fails
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}