package com.eventhub.tests;

import com.eventhub.models.request.EventRequest;
import com.eventhub.models.request.RegisterRequest;
import com.eventhub.models.response.EventResponse;
import com.eventhub.services.AuthService;
import com.eventhub.services.EventService;
import com.eventhub.specs.ResponseSpecs;
import com.eventhub.utils.TestDataReader;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class EventTest extends BaseTest {
    private EventService eventService;
    private EventRequest event;
    private int eventId;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        // fresh user, so no environment variables are needed
        String email = "qa_" + System.currentTimeMillis() + "@example.com";
        String token = new AuthService()
                .register(new RegisterRequest(email, "Test@12345"))
                .then().spec(ResponseSpecs.created())
                .extract().path("token");

        eventService = new EventService(token);
        event = TestDataReader.read("testdata/event.json", EventRequest.class);
        event.setEventDate(Instant.now().plus(30, ChronoUnit.DAYS).toString());
    }
    @Test(groups = "smoke")
    public void createEvent(){
        EventResponse response = eventService.create(event)
                .then().spec(ResponseSpecs.created())
                .extract().as(EventResponse.class);
        Assert.assertTrue(response.isSuccess());
        Assert.assertEquals(response.getData().getTitle(), event.getTitle());
        Assert.assertEquals(response.getData().getAvailableSeats(), event.getTotalSeats());
        eventId = response.getData().getId();
    }
    @Test(dependsOnMethods = "createEvent")
    public void getEvent(){
        EventResponse response = eventService.getById(eventId).then().spec(ResponseSpecs.ok())
                .extract().as(EventResponse.class);
        Assert.assertEquals(response.getData().getTitle(), event.getTitle());
    }
    @Test(dependsOnMethods = "getEvent")
    public void updateEvent(){
        event.setTitle("QA Summit Updated");
        EventResponse response = eventService.update(eventId, event).then().spec(ResponseSpecs.ok())
                .extract().as(EventResponse.class);
        Assert.assertEquals(response.getData().getTitle(), event.getTitle());
    }
    @Test(dependsOnMethods = "updateEvent")
    public void deleteEvent(){
        eventService.delete(eventId).then().spec(ResponseSpecs.ok());
        eventService.getById(eventId).then().statusCode(404);    }

}
