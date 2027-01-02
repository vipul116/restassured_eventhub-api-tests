package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BookingResponse {
    private boolean success;
    private BookingData data;// the booking is nested under "data"

    public boolean isSuccess() {
        return success;
    }

    public BookingData getData() {
        return data;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public void setData(BookingData data) {
        this.data = data;
    }
}