/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.controllers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import sample.model.Guest;
import sample.model.I_List;
import sample.model.Room;
import sample.utils.Utils;

public class GuestList extends ArrayList<Guest> implements I_List {
    private ArrayList<Room> ListRoom = new ArrayList();

    @Override
    public void importRoomData() {
        ListRoom.clear();
        File filePath = new File("Active_Room_List.txt");
        int count = 0;
        if (filePath.exists()) {
            try {
                FileReader fr = new FileReader(filePath);
                BufferedReader br = new BufferedReader(fr);
                String line = "";
                while (true) {
                    line = br.readLine();
                    if (line == null) {
                        break;
                    }
                    count++;
                    String roomField[] = line.split(";");
                    if (roomField.length == 6) {
                        String id = roomField[0].trim();
                        String name = roomField[1].trim();
                        String type = roomField[2].trim();
                        double dailyRate = Double.parseDouble(roomField[3].trim());
                        int capacity = Integer.parseInt(roomField[4].trim());
                        String description = roomField[5].trim();
                        if (getRoomByID(id) == null && dailyRate > 0 && capacity > 0) {
                            ListRoom.add(new Room(id, name, type, dailyRate, capacity, description));
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Cannot read line data.Please check it.");
            }
        }
        if (!ListRoom.isEmpty()) {
            System.out.println(ListRoom.size() + " rooms successfully loaded.");
            System.out.println(count - ListRoom.size() + " entries failed.");
        }
    }

    public Room getRoomByID(String idRoom) {
        Room rm = null;
        for (Room r : ListRoom) {
            if (r.getId().equalsIgnoreCase(idRoom)) {
                rm = r;
            }
        }
        return rm;
    }

    public void displayRoomList() {
        if (ListRoom.isEmpty()) {
            System.out.println("Room list is currently empty, not loaded yet.");
        } else {
            System.out.println("Active Room List.");
            System.out.println("RoomID | RoomName           | Type     | Rate  | Capacity | Furniture");
            System.out.println("-------+--------------------+----------+-------+----------+--------------------");
            for (Room r : ListRoom) {
                System.out.printf("%-7s| %-19s| %-9s|%6.1f |%9d | %-19s\n", r.getId(), r.getName(), r.getType(), r.getDailyRate(), r.getCapacity(), r.getDescription());
            }
        }
    }

    public void enterGuest() {
        String nationalID;
        Guest guestDuplicated;
        do {
            nationalID = Utils.regexString("Enter National ID(12 digits): ", "Wrong.", "^\\d{12}$");
            guestDuplicated = getGuestByID(nationalID);
            if (guestDuplicated != null) {
                System.out.println("Duplicated National ID.Input again!");
            }
        } while (guestDuplicated != null);
        String fullName = Utils.regexString("Enter Full Name: ", "From 2 to 25 characters.Input again!", "^.{2,25}$");
        Date birthDate = Utils.getDate("Enter BirthDate(dd/MM/yyyy): ", "Wrong.Input again!");
        int choiceGender = Utils.getAnInteger("Enter choice(1.Male or 2.Female): ", "Just 1 or 2", 1, 2);
        String gender;
        if (choiceGender == 1) {
            gender = "Male";
        } else {
            gender = "Female";
        }
        String phoneNumber = Utils.regexString("Enter Phone Number(10 digits): ", "Wrong.Input again!", "^[0]\\d{9}$");
        displayRoomList();
        String roomID = Utils.regexString("Enter Room ID[Rxxx]: ", "x is digits.", "^[R|r]\\d{3}$");
        Room r = getRoomByID(roomID);
        if (r == null) {
            System.out.println("Room doest not exist.");
            System.out.println("Fail.");
        } else {
            int rentalDays = Utils.getAnInteger("Enter Rental Days: ", "More than 0", 1);
            Date startDate, now;
            do {
                startDate = Utils.getDate("Enter Start Date(dd/MM/yyyy): ", "Wrong.");
                now = new Date();
                if (startDate.compareTo(now) < 0) {
                    System.out.println("Start Date must be a future date.");
                }
            } while (startDate.compareTo(now) < 0);
            String nameCotenant = Utils.getString("Enter Name Of Co-tenant: ", "Not blank.");
            this.add(new Guest(nationalID, fullName, birthDate, gender, phoneNumber, roomID, rentalDays, startDate, nameCotenant));
            System.out.println("Guest registered successfully for room: " + roomID);
            System.out.println("Rental from " + Utils.sdf.format(startDate) + " for " + rentalDays + " days");
        }
    }

    public Guest getGuestByID(String nationalID) {
        Guest guest = null;
        for (Guest g : this) {
            if (g.getNationalID().equalsIgnoreCase(nationalID)) {
                guest = g;
            }
        }
        return guest;
    }

    @Override
    public void updateGuest() {
        String nationalID = Utils.regexString("Enter National ID(12 digits): ", "Wrong.", "^\\d{12}$");
        Guest g = getGuestByID(nationalID);
        if (g == null) {
            System.out.println("No guest found with the requested ID!");
        } else {
            System.out.println("Guest information updated for ID: " + g.getNationalID());
            String newFullName = Utils.updateRegexString("Enter New FullName: ", g.getFullName(), "^.{2,25}$");
            g.setFullName(newFullName);
            Date newBirthDate = Utils.updateDate("Enter New Birth Date: ", g.getBirthDate());
            g.setBirthDate(newBirthDate);
            String confirmGender = Utils.regexString("Change Gender(y/n): ", "Just y or n", "^[Y|y|N|n]$");
            if (confirmGender.equalsIgnoreCase("y")) {
                if (g.getGender().equalsIgnoreCase("Male")) {
                    g.setGender("Female");
                } else {
                    g.setGender("Male");
                }
            }
            String newPhoneNumber = Utils.updateRegexString("Enter New Phone Number: ", g.getPhoneNumber(), "[0]\\d{9}$");
            g.setPhoneNumber(newPhoneNumber);
            String newRoomID = Utils.sc.nextLine();
            if (!newRoomID.equalsIgnoreCase(g.getRoomID())) {
                Room r = getRoomByID(newRoomID);
                if (r == null) {
                    System.out.println("Room doest not exist.");
                } else {
                    g.setRoomID(newRoomID);
                }
            }
            int newRentalDays = Utils.updateAnInteger("Enter New Rental Days: ", 1, g.getRentalDays());
            g.setRentalDays(newRentalDays);
            Date newStartDate = Utils.updateDate("Enter New Start Date(dd/MM/yyyy): ", g.getStartDate());
            Date now = new Date();
            if (newStartDate.compareTo(now) < 0) {
                System.out.println("Start Date must be a future date.");
            } else {
                g.setStartDate(newStartDate);
            }
            String newNameCotenant = Utils.updateString("Enter New Name Cotenant: ", g.getNameCotenant());
            g.setNameCotenant(newNameCotenant);
            System.out.println("Update successful.");
        }
    }

    @Override
    public void searchGuest() {
        String nationalID = Utils.regexString("Enter National ID(12 digits): ", "Wrong.", "^\\d{12}$");
        Guest g = getGuestByID(nationalID);
        if (g == null) {
            System.out.println("Not guest found with the request ID : " + nationalID);
        } else {
            System.out.println("----------------------------------------------------------------------");
            System.out.println("Guest information [National ID: " + nationalID + "]");
            System.out.println("----------------------------------------------------------------------");
            System.out.println(" Full name     : " + g.getFullName());
            System.out.println(" Phone number  : " + g.getPhoneNumber());
            System.out.println(" Birth date    : " + Utils.sdf.format(g.getBirthDate()));
            System.out.println(" Gender        : " + g.getGender());
            System.out.println("----------------------------------------------------------------------");
            System.out.println(" Rental room   : " + g.getRoomID());
            System.out.println(" Check in      : " + Utils.sdf.format(g.getStartDate()));
            System.out.println(" Rental days   : " + g.getRentalDays());
            String dateCheckOut = null;
            try {
                Calendar cal = Calendar.getInstance();
                cal.setTime(g.getStartDate());
                cal.add(Calendar.DAY_OF_MONTH, g.getRentalDays());
                dateCheckOut = Utils.sdf.format(cal.getTime());
            } catch (Exception e) {
                System.out.println("Invalid date check out.");
            }
            System.out.println(" Check out     : " + dateCheckOut);
            System.out.println("----------------------------------------------------------------------");
            System.out.println("Room information:");
            Room r = getRoomByID(g.getRoomID());
            System.out.println(" + ID       : " + r.getId());
            System.out.println(" + Room     : " + r.getName());
            System.out.println(" + Type     : " + r.getType());
            System.out.println(" + Daly rate: " + r.getDailyRate() + "$");
            System.out.println(" + Capacity : " + r.getCapacity());
            System.out.println(" + Funiture : " + r.getDescription());
        }
    }

    @Override
    public void deleteGuest() {
        String nationalID = Utils.regexString("Enter National ID(12 digits): ", "Wrong.", "^\\d{12}$");
        Guest g = getGuestByID(nationalID);
        if (g == null) {
            System.out.println("Booking details for ID could not be found");
        } else {
            Date now = new Date();
            if (g.getStartDate().compareTo(now) <= 0) {
                System.out.println("The room booking for this guest cannot be cancelled.");
            } else {
                String confirm = Utils.regexString("Are you sure delete(y/n): ", "Just y or n.", "^[Y|y|N|n]$");
                if (confirm.equalsIgnoreCase("y")) {
                    System.out.println("The booking asociated with ID " + nationalID + " has been successfully canceled.");
                } else {
                    System.out.println("You cancel.Fail");
                }
            }
        }
    }

    @Override
    public void listVacantRooms() {
        ArrayList<Room> listVacantRooms = new ArrayList();
        boolean checkExistRoom = false;
        for (Room r : ListRoom) {
            for (Guest g : this) {
                checkExistRoom = false;
                if (r.getId().equalsIgnoreCase(g.getRoomID())) {
                    checkExistRoom = true;
                }
            }
            if (checkExistRoom == false) {
                listVacantRooms.add(r);
            }
        }
        if (listVacantRooms.isEmpty()) {
            System.out.println("All rooms have currently been rented out; no rooms are available");
        } else {
            System.out.println("Available Room List.");
            System.out.println("RoomID | RoomName           | Type     | Rate  | Capacity | Furniture");
            System.out.println("-------+--------------------+----------+-------+----------+--------------------");
            for (Room r : listVacantRooms) {
                System.out.printf("%-7s| %-19s| %-9s|%6.1f |%9d | %-19s\n", r.getId(), r.getName(), r.getType(), r.getDailyRate(), r.getCapacity(), r.getDescription());
            }
        }
    }
    @Override
    public void monthlyRevenueReport(){
        String targetMonth = Utils.getString("Enter Month and Year (MM/YYYY): ", "Invalid");
        ArrayList<Guest> listReport = new ArrayList();
        for (Guest g : this) {
            String startDate = Utils.sdf.format(g.getStartDate());
            if(startDate.contains(targetMonth)){
                listReport.add(g);
            }
        }
        if(listReport.isEmpty()){
            System.out.println("There is no data on guests who have rented rooms.");
        }else{
            HashMap<String, Integer> mapIDRoom = new HashMap();
            for (Guest g : listReport) {
               mapIDRoom.put(g.getRoomID(), 1);
            }
            System.out.println("Monthly Revenue Report: " + targetMonth);
            System.out.println("-------+--------------------+----------+-------+----------");
            System.out.println("RoomID | RoomName           | Type     | Rate  | Amount   ");
            System.out.println("-------+--------------------+----------+-------+----------");
            for (String roomID : mapIDRoom.keySet()) {
                int countRoom = 0;
                for (Guest g : listReport) {
                    if(roomID.equalsIgnoreCase(g.getRoomID())){
                        countRoom++;
                    }
                }
                Room r = getRoomByID(roomID);
                System.out.printf("%-7s| %-19s| %-9s|%6.1f | %-10.1f$\n", r.getId(), r.getName(), r.getType(), r.getDailyRate(), r.getDailyRate() * countRoom);
            }
        }
    }

    @Override
    public void revenueReport(){
        HashMap<String, Integer> mapTypeRoom = new HashMap();
        for (Guest g : this) {
            Room r = getRoomByID(g.getRoomID());
            mapTypeRoom.put(r.getType(), 1);
        }
        System.out.println("--------------------------");
        System.out.println("  Room type  | Amount     ");
        System.out.println("--------------------------");
        for (String typeRooom : mapTypeRoom.keySet()) {
            double amount = 0;
            for (Guest g : this) {
                Room r = getRoomByID(g.getRoomID());
                if(typeRooom.equalsIgnoreCase(r.getType())){
                    amount = amount + r.getDailyRate();
                }
            }
            System.out.printf("  %-11s|%12.1f\n", typeRooom, amount);
        }
    }
    
    @Override
    public void saveDataToFile() {
        boolean checkFile = true;
        try {
            FileOutputStream fos = new FileOutputStream("guestInfo.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println("Save data to guestInfo.dat fail!");
            checkFile = false;
        }
        if (checkFile) {
            System.out.println("Save data to guestInfo.dat successfully!");
        }
    }

    @Override
    public void loadDataFromFile() {
        ArrayList<Guest> listFile = new ArrayList();
        try {
            FileInputStream fis = new FileInputStream("guestInfo.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            listFile = (ArrayList<Guest>) ois.readObject();
            ois.close();
            fis.close();
        } catch (Exception e) {
            System.out.println("Read data to guestInfo.dat fail!");
        }
        if(!listFile.isEmpty()){
            for (Guest g : listFile) {
                this.add(g);
            }
        }
    }
}
