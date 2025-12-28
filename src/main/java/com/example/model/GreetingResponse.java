package com.example.model;

public class GreetingResponse {
    private String message;
    private String timeOfDay;

    public GreetingResponse() {
    }

    public GreetingResponse(String message, String timeOfDay) {
        this.message = message;
        this.timeOfDay = timeOfDay;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }
}
