package com.smartcampus.api.model;

//ApiMessage class is used to represent successful responses in the API.

public class ApiMessage {

    // This field stores the message
    private String message;

    public ApiMessage() {
    }


    //Constructor to create an ApiMessage with a specific message
    public ApiMessage(String message) {
        this.message = message;
    }


    //Getter method to retrieve the message
    public String getMessage() {
        return message;
    }


    //Setter method to update the message
    public void setMessage(String message) {
        this.message = message;
    }
}