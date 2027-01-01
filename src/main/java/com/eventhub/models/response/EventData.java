package com.eventhub.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class EventData {

        private int id;
        private String title;
        private String price;        // the API returns it as a string
        private int totalSeats;
        private int availableSeats;

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getPrice() {
            return price;
        }

        public int getTotalSeats() {
            return totalSeats;
        }

        public int getAvailableSeats() {
            return availableSeats;
        }
        public void setId(int id) {
            this.id = id;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setPrice(String price) {
            this.price = price;
        }

        public void setTotalSeats(int totalSeats) {
            this.totalSeats = totalSeats;
        }

        public void setAvailableSeats(int availableSeats) {
            this.availableSeats = availableSeats;
        }
    }
