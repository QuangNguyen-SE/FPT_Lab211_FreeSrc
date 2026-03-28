/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controll;

import java.util.Date;
import Models.*;
import Tools.*;
import View.menuView;
import com.sun.imageio.plugins.common.I18N;
import java.util.ArrayList;
import java.util.HashMap;
/**
 *
 * @author LENOVO
 */
public class ListController {

    RoomList rList;
    GuestList gList;

    public ListController() {
        rList = new RoomList();
        gList = new GuestList();
    }

    public void load_Room_List() {
        System.out.println("\n-------------DATA LOADING---------------");
        rList.readTxtFile();
    }

    public void display_Room_Available() {
        if (rList.isListEmpty()) {
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Room list is currently empty, not loaded yet !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        rList.displayRoomList();
    }
    
    public void registration_Guest() {
        
        if (rList.isListEmpty()) {
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Room list is currently empty, not loaded yet !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        
        //Data fields
        String national_ID="";
        String full_Name="";
        Date birthdate=null;
        String gender="";
        String phone="";
        String room_ID="";
        int number_of_rental_Days=0;
        Date start_Date=null;
        Date now = new Date();
        String name_cotenant="";
        //Data fields
        if(rList.isListEmpty()){
            System.out.println("\n--------------WARNING-------------");
            System.out.println("ROOM LIST not loaded data yet !!!");
            System.out.println("-----------------------------------\n");
            System.out.println("");
            if(menuView.askingChoice("Do you want to back to main menu to loaded?"))
                return;
        }
        
        do{
        //National ID input fields
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Id must have 12 digit !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            national_ID = Inputter.inputUniqueString("Enter national ID here: ", 
                    "Invalid input!!!", 
                    Regex.regex_NationalID,
                    id->gList.searchID(id)==null
                    );
        //Name 
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Name must have 2-25 letters !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            full_Name = Inputter.inputString("Enter name here: ", "Invalid input !!!", Regex.regex_Name);
        //Birthday
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Birthday must correct format (day/month/year) !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            birthdate = Inputter.inputDate("Enter birthdate here: ", "Invalid input !!!", DataFormatter.format_DayMonthYear);
        //Gender
            int choice=0;
            do{
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("Gender choice:");
                System.out.println("\t1: Male !!!");
                System.out.println("\t2: Female!!!");
                System.out.println("---------------------------------");
                System.out.println("");
                choice=Inputter.inputPositiveNumber("Enter your choice: ", "Invalid input !!!");
                switch (choice) {
                    case 1:
                        gender= "Male";
                        break;
                    case 2:
                        gender= "Female";
                        break;
                    default:
                        System.out.println("\n-----------ERROR ALERT----------");
                        System.out.println("Input is not in orders !!!");
                        System.out.println("---------------------------------\n");
                        choice=0;
                        break;
                }
            }while(choice==0);
        //Phone    
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Phone must have exactly 10 digit recording to Viet Nam phone !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            phone=Inputter.inputUniqueString("Enter phone: ", 
                    "Input invalid", 
                    Regex.regex_Phone, 
                    p->gList.searchPhone(p)==null
            );
        //ROOM ID and CHECK-IN DATE
            do{
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("ROOM ID and CHECK-IN DATE should not duplicate data !!!");
                System.out.println("----------------------------------");
                System.out.println("");
                do{
                    System.out.println("--------------NOTICE-------------");
                    System.out.println("Room ID must be exist and correct format(R000) !!!");
                    System.out.println("----------------------------------");
                    System.out.println("");
                    room_ID = Inputter.inputString("Enter room id here:", "Invalid input !!!", Regex.regex_RoomID);
                }while(rList.searchRoomID(room_ID)==null);
                do{
                    System.out.println("\n--------------NOTICE-------------");
                    System.out.println("Check-in date must be in the future !!!");
                    System.out.println("Check-in date must be correct format (Day/Month/Year)!!!");
                    System.out.println("----------------------------------");
                    System.out.println("");
                    start_Date=Inputter.inputDate("Enter check-in date: ", "Invalid format !!!", DataFormatter.format_DayMonthYear);
                    if(start_Date.compareTo(now)>0){
                        break;
                    }else{
                        System.out.println("Check-in date must in the future!!!");
                    }
                }while(true);
            }while(gList.isDuplicate(room_ID, start_Date));
        //Number of rental days
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Number of rental days must larger than 0");
            System.out.println("----------------------------------");
            System.out.println("");
            number_of_rental_Days = Inputter.inputNumberLargerThan("Enter number of rental days: ", "Invalid input!!!", 0);
            
            if(menuView.askingChoice("Do you want to enter cotenant?")){
                name_cotenant=Inputter.inputString("Enter name of contenant here: ", "Invalid name!!!", Regex.regex_Name);
                gList.addNew(new Guest(national_ID, full_Name, birthdate, gender, phone, room_ID, number_of_rental_Days, start_Date, name_cotenant));
            }else{
                gList.addNew(new Guest(national_ID, full_Name, birthdate, gender, phone, room_ID, number_of_rental_Days, start_Date));
            }
            System.out.println("\n-----------BOOKING SUCCESSFULLY----------");
            System.out.println("Guest registered successfully for room: " + room_ID);
            System.out.println("Rental from " + DataFormatter.sdf.format(start_Date) + " for " + number_of_rental_Days + " days");
            System.out.println("----------------------------------------\n");
        }while(menuView.askingChoice("Do you want to enter another guest?"));
    }
    
    public void update_GuestStayInformations(){
        
        if (rList.isListEmpty()) {
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Room list is currently empty, not loaded yet !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        
        //Data fields
        String national_ID="";
        String full_Name="";
        Date birthdate=null;
        String gender="";
        String phone="";
        String room_ID="";
        int number_of_rental_Days=0;
        Date start_Date=null;
        Date now = new Date();
        String name_cotenant="";
        //Data fields
        if(rList.isListEmpty()){
            System.out.println("\n--------------WARNING-------------");
            System.out.println("ROOM LIST not loaded data yet !!!");
            System.out.println("-----------------------------------\n");
            return;
        }
        if(gList.isListEmpty()){
            System.out.println("\n--------------WARNING-------------");
            System.out.println("GUEST LIST don't have any data!!!");
            System.out.println("-----------------------------------\n");
            return;
        }
        
        do{
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Id must have 12 digit !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            national_ID = Inputter.inputString("Enter national ID here: ", 
                    "Invalid input!!!", 
                    Regex.regex_NationalID
            );
            if(gList.searchID(national_ID) != null){
                break;
            }else{
                System.out.println("No guest found with this requested ID !!!");
            }
            if(menuView.askingChoice("Do you want to try enter another id?"))
                return;
        }while(true);
        
        //Name 
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Name must have 2-25 letters !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            full_Name = Inputter.inputString("Enter name here: ", "Invalid input !!!", Regex.regex_Name);
        //Birthday
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Birthday must correct format (day/month/year) !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            birthdate = Inputter.inputDate("Enter birthdate here: ", "Invalid input !!!", DataFormatter.format_DayMonthYear);
        //Gender
            int choice=0;
            do{
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("Gender choice:");
                System.out.println("\t1: Male !!!");
                System.out.println("\t2: Female!!!");
                System.out.println("---------------------------------");
                System.out.println("");
                choice=Inputter.inputPositiveNumber("Enter your choice: ", "Invalid input !!!");
                switch (choice) {
                    case 1:
                        gender= "Male";
                        break;
                    case 2:
                        gender= "Female";
                        break;
                    default:
                        System.out.println("\n-----------ERROR ALERT----------");
                        System.out.println("Input is not in orders !!!");
                        System.out.println("---------------------------------\n");
                        choice=0;
                        break;
                }
            }while(choice==0);
        //Phone    
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Phone must have exactly 10 digit recording to Viet Nam phone !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            phone=Inputter.inputUniqueString("Enter phone: ", 
                    "Input invalid", 
                    Regex.regex_Phone, 
                    p->gList.searchPhone(p)==null
            );
        //ROOM ID and CHECK-IN DATE
            do{
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("ROOM ID and CHECK-IN DATE should not duplicate data !!!");
                System.out.println("----------------------------------");
                System.out.println("");
                do{
                    System.out.println("--------------NOTICE-------------");
                    System.out.println("Room ID must be exist and correct format(R000) !!!");
                    System.out.println("----------------------------------");
                    System.out.println("");
                    room_ID = Inputter.inputString("Enter room id here:", "Invalid input !!!", Regex.regex_RoomID);
                }while(rList.searchRoomID(room_ID)==null);
                do{
                    System.out.println("\n--------------NOTICE-------------");
                    System.out.println("Check-in date must be in the future !!!");
                    System.out.println("Check-in date must be correct format (Day/Month/Year)!!!");
                    System.out.println("----------------------------------");
                    System.out.println("");
                    start_Date=Inputter.inputDate("Enter check-in date: ", "Invalid format !!!", DataFormatter.format_DayMonthYear);
                    if(start_Date.compareTo(now)>0){
                        break;
                    }else{
                        System.out.println("Check-in date must in the future!!!");
                    }
                }while(true);
            }while(gList.isDuplicate(room_ID, start_Date));
        //Number of rental days
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Number of rental days must larger than 0");
            System.out.println("----------------------------------");
            System.out.println("");
            number_of_rental_Days = Inputter.inputNumberLargerThan("Enter number of rental days: ", "Invalid input!!!", 0);
            
            if(menuView.askingChoice("Do you want to enter cotenant?")){
                name_cotenant=Inputter.inputString("Enter name of contenant here: ", "Invalid name!!!", Regex.regex_Name);
                gList.updateGuestInfo(gList.findTheID(national_ID), new Guest(national_ID, 
                        full_Name, birthdate, gender, phone, room_ID, number_of_rental_Days, start_Date, name_cotenant));
            }else{
                gList.updateGuestInfo(gList.findTheID(national_ID), new Guest(national_ID, 
                        full_Name, birthdate, gender, phone, room_ID, number_of_rental_Days, start_Date));
            }
    }
    
    public void search_Guest(){
        
        if (rList.isListEmpty()) {
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Room list is currently empty, not loaded yet !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        
        String national_ID="";
        do{
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Id must have 12 digit !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            national_ID = Inputter.inputString("Enter national ID here: ", 
                    "Invalid input!!!", 
                    Regex.regex_NationalID
            );
            if(gList.searchID(national_ID) != null){
                break;
            }else{
                System.out.println("No guest found with this requested ID !!!");
            }
            if(menuView.askingChoice("Do you want to try enter another id?"))
                return;
        }while(true);
        Guest guest = gList.searchID(national_ID);
        if (guest == null) {
            System.out.println("Not guest found with the request ID : " + national_ID);
        } else {
            System.out.println("----------------------------------------------------------------------");
            System.out.println("Guest information [National ID: " + national_ID + "]");
            System.out.println("----------------------------------------------------------------------");
            System.out.println(" Full name     : " + guest.getFull_Name());
            System.out.println(" Phone number  : " + guest.getPhone());
            System.out.println(" Birth date    : " + DataFormatter.sdf.format(guest.getBirthDate()));
            System.out.println(" Gender        : " + guest.getGender());
            System.out.println("----------------------------------------------------------------------");
            System.out.println(" Rental room   : " + guest.getRoom_ID());
            System.out.println(" Check in      : " + DataFormatter.sdf.format(guest.getStart_Date()));
            System.out.println(" Rental days   : " + guest.getNumber_of_rental_Days());
            System.out.println(" Check out     : " + guest.getEndDate());
            System.out.println("----------------------------------------------------------------------");
            try{
                Room room = rList.searchRoomID(guest.getRoom_ID());
                System.out.println(" + ID       : " + room.getRoomID());
                System.out.println(" + Room     : " + room.getRoomName());
                System.out.println(" + Type     : " + room.getRoomType());
                System.out.println(" + Daly rate: " + room.getDailyRate() + "$");
                System.out.println(" + Capacity : " + room.getCapacity());
                System.out.print(" + Funiture : "); 
                for (String furniture : room.getFurnitureDescription()) {
                    System.out.print(furniture+",");
                }
                System.out.println("----------------------------------------------------------------------");
                System.out.println("");
            }catch(Exception ex){
                System.out.println("Room List is empty");
            }
        }
        
    }
    
    public void delete_Guest(){
        
        if (rList.isListEmpty()) {
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Room list is currently empty, not loaded yet !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        
        String national_ID="";
        Date now = new Date();
        Guest guest = null;
        do{
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("Id must have 12 digit !!!");
            System.out.println("---------------------------------");
            System.out.println("");
            national_ID = Inputter.inputString("Enter national ID here: ", 
                    "Invalid input!!!", 
                    Regex.regex_NationalID
            );
            if(gList.searchID(national_ID) == null){
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("No guest found with this requested ID !!!");
                System.out.println("---------------------------------");
                break;
            }else{
                guest = gList.searchID(national_ID);
                if(guest.getStart_Date().compareTo(now) <=0){
                    System.out.println("\n--------------RESULT-------------");
                    System.out.println("This booking can't cancel !!!");
                    System.out.println("-----------------------------------\n");
                }else if(menuView.askingChoice("Do you really want to cancel this booking ?")){
                    gList.removeGuestByID(national_ID);
                    System.out.println("\n--------------RESULT-------------");
                    System.out.println("Successfully cancel !!!");
                    gList.removeGuestByID(national_ID);
                    System.out.println("-----------------------------------\n");
                }else{
                    System.out.println("\n--------------RESULT-------------");
                    System.out.println("Returning to main menu !!!");
                    System.out.println("---------------------------------");
                    System.out.println("");
                    break;
                }
            }
        }while(menuView.askingChoice("Do you want to cancel another guest?"));
        
    }
    
    public void display_VacantRoomList(){
        if(rList.isListEmpty()){
            System.out.println("\n--------------WARNING-------------");
            System.out.println("ROOM LIST not loaded data yet !!!");
            System.out.println("-----------------------------------\n");
            return;
        }
        boolean isRoomExist = false;
        RoomList vList = new RoomList();
        for (Room room : rList.rList) {
            for (Guest guest : gList.gList) {
                isRoomExist = false;
                if(room.getRoomID().equalsIgnoreCase(guest.getRoom_ID())){
                    isRoomExist=true;
                    break;
                }
            }
            if(!isRoomExist){
                vList.addNew(room);
            }
        }
        if(vList.isListEmpty()){
            System.out.println("\n--------------RESULT-------------");
            System.out.println("All rooms have currently been rented out; no rooms are available !!!");
            System.out.println("-----------------------------------\n");
            return;
        }else{
            vList.displayRoomList();
            vList.deleteAll();
        }
    }
    
    private int countTotalDayUsingRoom(String roomID){
        int total=0;
        for (Guest guest : gList.gList) {
            if(guest.getRoom_ID().equalsIgnoreCase(roomID)){
                total+=guest.getNumber_of_rental_Days();
            }
        }
        return total;
    }
    
    public void monthlyRevenueReport(){
        if(rList.isListEmpty()){
            System.out.println("\n--------------WARNING-------------");
            System.out.println("ROOM LIST not loaded data yet !!!");
            System.out.println("-----------------------------------\n");
            return;
        }
        System.out.println("\n--------------NOTICE-------------");
        System.out.println("Date must correct format (Month/Year) !!!");
        System.out.println("---------------------------------");
        String getDate = Inputter.inputStrDate("Enter date (M/Y) here: ", "Invalid input !!!", DataFormatter.format_MonthYear);
        GuestList listReport = new GuestList();
        String check_in ="";
        for (Guest guest : gList.gList) {
            check_in = DataFormatter.sdf.format(guest.getStart_Date());
            if(check_in.contains(getDate)){
                listReport.addNew(guest);
            }
        }
        if(listReport.isListEmpty()){
            System.out.println("\n--------------RESULT-------------");
            System.out.println("There is no data on guests who have rented rooms.");
            System.out.println("-----------------------------------\n");
            return;
        }else{
            int countRoom=0;
            HashMap<String, Integer> mapRoomId = new HashMap<>();
            for (Guest guest : listReport.gList) {
                mapRoomId.put(guest.getRoom_ID(), countTotalDayUsingRoom(guest.getRoom_ID()));
            }
            System.out.println("");
            System.out.println("Monthly Revenue Report: "+check_in);
            System.out.println("-------+--------------------+----------+------------+-------------");
            System.out.println("RoomID | RoomName           | Type     | Rate       | Amount      ");
            System.out.println("-------+--------------------+----------+------------+-------------");
            for (String roomId : mapRoomId.keySet()) {
                for (Guest guest : gList.gList) {
                    if(guest.getRoom_ID().equalsIgnoreCase(roomId)){
                        countRoom++;
                    }
                }
                Room room = rList.searchRoomID(roomId);
                System.out.printf("%-7s| %-19s| %-9s|%-12s| %-10s\n", room.getRoomID(), 
                        room.getRoomName(), room.getRoomType(), DataFormatter.formatPrice(room.getDailyRate()), 
                        DataFormatter.formatPrice(room.getDailyRate() * countRoom * mapRoomId.get(room.getRoomID())));
            }
        }
    }
    
    private int countTotalDayUsingTypeRoom(String roomType){
        int total=0;
        for (Guest guest : gList.gList) {
            Room room = rList.searchRoomID(guest.getRoom_ID());
            if(room.getRoomType().equalsIgnoreCase(roomType)){
                total+= guest.getNumber_of_rental_Days();
            }
        }
        return total;
    }
    
    public void revenueReportByRoomType(){
        if(rList.isListEmpty()){
            System.out.println("\n--------------WARNING-------------");
            System.out.println("ROOM LIST not loaded data yet !!!");
            System.out.println("-----------------------------------\n");
            return;
        }
        HashMap<String, Integer> reportList = new HashMap<>();
        for (Guest guest : gList.gList) {
            Room room = rList.searchRoomID(guest.getRoom_ID());
            reportList.put(room.getRoomType(), countTotalDayUsingTypeRoom(room.getRoomType()));
        }
        double rate=0;
        System.out.println("");
        System.out.println("-------------+------------");
        System.out.println("  Room type  | Amount     ");
        System.out.println("-------------+------------");
        for (String roomType : reportList.keySet()) {
            for (Guest guest : gList.gList) {
                Room room= rList.searchRoomID(guest.getRoom_ID());
                if(room.getRoomType().equalsIgnoreCase(roomType)){
                    rate+=room.getDailyRate();
                }
            }
            System.out.printf("  %-11s|%-12s\n", roomType,
                    DataFormatter.formatPrice(rate*reportList.get(roomType))
                    );
        }
    }
    
    public void saveData(){
        System.out.println("\n-----------SYSTEM ALERT----------");
        System.out.println("Saving....!!!");
        System.out.println("---------------------------------\n");
        gList.writeTxtFile();
        System.out.println("Saving successfully!!!");
        System.out.println("\n-----------SYSTEM ALERT----------");
        System.out.println("RETURNING TO MENU....!!!");
        System.out.println("---------------------------------\n");
    }
    
    public void loadData(){
        gList.readTxtFile();
    }
    
    public void showGuestList(){
        for (Guest guest : gList.gList) {
            gList.displayGuestInfo(guest.getNational_ID());
        }
    }
}