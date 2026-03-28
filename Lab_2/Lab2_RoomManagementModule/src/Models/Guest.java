/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Tools.DataFormatter;
import java.util.Calendar;
import java.util.Date;

/**
 *
 * @author LENOVO
 */
public class Guest {
    private String national_ID; //1
    private String full_Name;   //2
    private Date birthDate;     //3
    private String gender;      //4
    private String phone;       //5
    private String room_ID;     //6
    private int number_of_rental_Days;//7
    private Date start_Date;//8
    private String name_cotenant;//9

    public Guest() {
    }

    public Guest(String national_ID, String full_Name, Date birthDate, String gender, String phone, String room_ID, int number_of_rental_Days, Date start_Date) {
        this.national_ID = national_ID;
        this.full_Name = full_Name;
        this.birthDate = birthDate;
        this.gender = gender;
        this.phone = phone;
        this.room_ID = room_ID;
        this.number_of_rental_Days = number_of_rental_Days;
        this.start_Date = start_Date;
    }

    public Guest(String national_ID, String full_Name, Date birthDate, String gender, String phone, String room_ID, int number_of_rental_Days, Date start_Date, String name_cotenant) {
        this.national_ID = national_ID;
        this.full_Name = full_Name;
        this.birthDate = birthDate;
        this.gender = gender;
        this.phone = phone;
        this.room_ID = room_ID;
        this.number_of_rental_Days = number_of_rental_Days;
        this.start_Date = start_Date;
        this.name_cotenant = name_cotenant;
    }

    public String getNational_ID() {
        return national_ID;
    }

    public void setNational_ID(String national_ID) {
        this.national_ID = national_ID;
    }

    public String getFull_Name() {
        return full_Name;
    }

    public void setFull_Name(String full_Name) {
        this.full_Name = full_Name;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRoom_ID() {
        return room_ID;
    }

    public void setRoom_ID(String room_ID) {
        this.room_ID = room_ID;
    }

    public int getNumber_of_rental_Days() {
        return number_of_rental_Days;
    }

    public void setNumber_of_rental_Days(int number_of_rental_Days) {
        this.number_of_rental_Days = number_of_rental_Days;
    }

    public Date getStart_Date() {
        return start_Date;
    }

    public void setStart_Date(Date start_Date) {
        this.start_Date = start_Date;
    }

    public String getName_cotenant() {
        return name_cotenant;
    }

    public void setName_cotenant(String name_cotenant) {
        this.name_cotenant = name_cotenant;
    }
    
    public Date getEndDate(){
        Calendar cal = Calendar.getInstance();
        cal.setTime(start_Date);
        cal.add(cal.DATE, number_of_rental_Days);
        return cal.getTime();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Guest{");
        sb.append("national_ID=").append(national_ID);
        sb.append(", full_Name=").append(full_Name);
        sb.append(", birthDate=").append(birthDate);
        sb.append(", gender=").append(gender);
        sb.append(", phone=").append(phone);
        sb.append(", room_ID=").append(room_ID);
        sb.append(", number_of_rental_Days=").append(number_of_rental_Days);
        sb.append(", start_Date=").append(start_Date);
        sb.append(", name_cotenant=").append(name_cotenant);
        sb.append('}');
        return sb.toString();
    }
    
    public String displayInfo(){
        String format="%-12s|%-25s|%-15s|%-5s|%-10s|%-5s|%-5d|%-15s|%-25s";
        return String.format(format, national_ID,
                                     full_Name,
                                     DataFormatter.sdf.format(birthDate),
                                     gender,
                                     phone,
                                     room_ID,
                                     number_of_rental_Days,
                                     DataFormatter.sdf.format(start_Date),
                                     name_cotenant
                );       
    }
    
    public String displayInfoWithoutCotenant(){
        
        String format="%-12s|%-25s|%-15s|%-5s|%-10s|%-5s|%-5d|%-15s";
        return String.format(format, national_ID,
                                     full_Name,
                                     DataFormatter.sdf.format(birthDate),
                                     gender,
                                     phone,
                                     room_ID,
                                     number_of_rental_Days,
                                     DataFormatter.sdf.format(start_Date)
                );
    }
    
}
