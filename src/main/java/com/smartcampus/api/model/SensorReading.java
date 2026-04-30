package com.smartcampus.api.model;

//SensorReading class represents a single reading captured by a sensor.
public class SensorReading {

    private String id;
    private long timestamp;
    private double value;

    public SensorReading() {
    }

    //Parameterized constructor to initialize a SensorReading object

    public SensorReading(String id, long timestamp, double value) {
        this.id = id;
        this.timestamp = timestamp;
        this.value = value;
    }

    
    //Getter for reading ID
    public String getId() {
        return id;
    }


    //setter for reading id
    public void setId(String id) {
        this.id = id;
    }


    //Getter for timestamp
    public long getTimestamp() {
        return timestamp;
    }

    //Setter for timestamp
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

 
    //Getter for reading value
    public double getValue() {
        return value;
    }


    //Setter for reading value
    public void setValue(double value) {
        this.value = value;
    }
}