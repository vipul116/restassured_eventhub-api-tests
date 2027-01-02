package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BookingData {
    private int id;
    private int eventId;
    private String bookingRef;
    private int quantity;
    private String totalPrice;   // string, like price
    private String status;
    private EventData event;// reused from events

    public int getId() {
        return id;
    }

    public int getEventId() {
        return eventId;
    }

    public String getBookingRef() {
        return bookingRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public EventData getEvent() {
        return event;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setEventId(int eventId) {
        this.eventId = eventId;
    }
    public void setBookingRef(String bookingRef) {
        this.bookingRef = bookingRef;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void setTotalPrice(String totalPrice) {
        this.totalPrice = totalPrice;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setEvent(EventData event) {
        this.event = event;
    }
}
