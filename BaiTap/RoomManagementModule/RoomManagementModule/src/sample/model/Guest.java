/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.model;

import java.io.Serializable;
import java.util.Date;

public class Guest implements Serializable{
    private String nationalID;
    private String fullName;
    private Date birthDate;
    private String gender;
    private String phoneNumber;
    private String roomID;
    private int rentalDays;
    private Date startDate;
    private String nameCotenant;

    public Guest() {
    }
        
    public Guest(String nationalID, String fullName, Date birthDate, String gender, String phoneNumber, String roomID, int rentalDays, Date startDate, String nameCotenant) {
        this.nationalID = nationalID;
        this.fullName = fullName;
        this.birthDate = birthDate;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.roomID = roomID;
        this.rentalDays = rentalDays;
        this.startDate = startDate;
        this.nameCotenant = nameCotenant;
    }

    public String getNationalID() {
        return nationalID;
    }

    public void setNationalID(String nationalID) {
        this.nationalID = nationalID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getRoomID() {
        return roomID;
    }

    public void setRoomID(String roomID) {
        this.roomID = roomID;
    }

    public int getRentalDays() {
        return rentalDays;
    }

    public void setRentalDays(int rentalDays) {
        this.rentalDays = rentalDays;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public String getNameCotenant() {
        return nameCotenant;
    }

    public void setNameCotenant(String nameCotenant) {
        this.nameCotenant = nameCotenant;
    }

    @Override
    public String toString() {
        return "Guest{" + "nationalID=" + nationalID + ", fullName=" + fullName + ", birthDate=" + birthDate + ", gender=" + gender + ", phoneNumber=" + phoneNumber + ", roomID=" + roomID + ", rentalDays=" + rentalDays + ", startDate=" + startDate + ", nameCotenant=" + nameCotenant + '}';
    }
    
    
}
