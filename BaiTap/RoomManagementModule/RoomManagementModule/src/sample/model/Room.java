/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sample.model;

import java.io.Serializable;


public class Room implements Serializable{
    private String id;
    private String name;
    private String type;
    private double dailyRate;
    private int capacity;
    private String description;

    public Room() {
    }

    public Room(String id, String name, String type, double dailyRate, int capacity, String description) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.dailyRate = dailyRate;
        this.capacity = capacity;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Room{" + "id=" + id + ", name=" + name + ", type=" + type + ", dailyRate=" + dailyRate + ", capacity=" + capacity + ", description=" + description + '}';
    }
    
    
}
