package com.eventhub.services;

import com.eventhub.models.request.EventRequest;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class EventService extends AuthenticatedService{

    public EventService(String token){
        super(token);
    }

    @Override
    protected String basePath(){
        return "/events";
    }

    public Response create(EventRequest event) {
        return request().body(event).when().post();
    }

    public Response getById(int id) {
        return request().when().get("/{id}", id);
    }
    public Response update(int id, EventRequest event){
        return request().body(event).when().put("/{id}", id);
    }
    public Response delete(int id) {
        return request().when().delete("/{id}", id);
    }
}
