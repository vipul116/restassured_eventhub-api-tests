package com.eventhub.services;

import com.eventhub.models.request.BookingRequest;
import com.eventhub.models.request.EventRequest;
import io.restassured.response.Response;

public class BookingService extends AuthenticatedService {

    public BookingService(String token) {
        super(token);
    }

    @Override
    protected String basePath() {
        return "/bookings";
    }

    public Response create(BookingRequest booking) {
        return request().body(booking).when().post();
    }
    public Response getById(int id) {
        return request().when().get("/{id}", id);
    }

    public Response getByRef(String ref) {
        return request().when().get("/ref/{ref}", ref);
    }

    public Response cancel(int id){
        return request().when().delete("/{id}", id);
    }


}
