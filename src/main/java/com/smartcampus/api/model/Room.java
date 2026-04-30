package com.smartcampus.api.model;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Room class represents a physical room in the smart campus system.
 * It stores room details and the list of associated sensor IDs.
 */
public class Room {

    // Unique identifier of the room
    private String id;

    // Name of the room
    private String name;

    // Maximum capacity of the room
    private int capacity;

    // List of sensor IDs assigned to this room
    // CopyOnWriteArrayList is used for thread-safe operations
    private List<String> sensorIds = new CopyOnWriteArrayList<>();

    public Room() {
    }


    //Parameterized constructor to initialize a Room object
    public Room(String id, String name, int capacity, List<String> sensorIds) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        
        this.sensorIds = sensorIds != null ? sensorIds : new CopyOnWriteArrayList<>();
    }

    //Getter for room ID
    public String getId() {
        return id;
    }

    //Setter for room ID
    public void setId(String id) {
        this.id = id;
    }

    //Getter for room name
    public String getName() {
        return name;
    }

    //Setter for room name
    public void setName(String name) {
        this.name = name;
    }
    
    //Getter for room capacity
    public int getCapacity() {
        return capacity;
    }
    //Setter for room capacity
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    //Getter for sensor ID list
    public List<String> getSensorIds() {
        return sensorIds;
    }
    //Setter for sensor ID list
    public void setSensorIds(List<String> sensorIds) {

        this.sensorIds = sensorIds != null ? sensorIds : new CopyOnWriteArrayList<>();
    }
}