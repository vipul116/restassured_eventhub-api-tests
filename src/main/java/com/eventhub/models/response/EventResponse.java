package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EventResponse {
    private boolean success;
    private EventData data;// the event is nested under "data"

    public boolean isSuccess() {
        return success;
    }

    public EventData getData() {
        return data;
    }
    public void setSuccess(boolean success) {
        this.success = success;
    }
    public void setData(EventData data) {
        this.data = data;
    }
}
