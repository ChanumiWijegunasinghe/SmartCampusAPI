package com.smartcampus.api.model;

//ApiError class is used to represent error responses in the API.
public class ApiError {

    // This field stores the error message
    private String error;

    public ApiError() {
    }

    //Constructor to create an ApiError with a specific message
    public ApiError(String error) {
        this.error = error;
    }

    //Getter method to retrieve the error message
    public String getError() {
        return error;
    }

    //Setter method to update the error message
    public void setError(String error) {
        this.error = error;
    }
}