/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controll;
import Models.Guest;
import Models.Room;
import Tools.DataFormatter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author LENOVO
 */
public class GuestList implements FileIO{
    
    ArrayList<Guest> gList;

    public GuestList() {
        gList= new ArrayList();
    }

    @Override
    public void readTxtFile() {
        File file = new File("guestData.txt");
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(file));
            while(br.ready()){
                String line = br.readLine();
                if(line.length()==0){
                    continue;
                }
                String[] info = line.trim().split("\\|");
                if(isIdExist(info[0])){
                    System.out.println("Some data have the same id !!!");
                }else{
                    if(info.length==8){
                        gList.add(new Guest(info[0].trim(), 
                                            info[1].trim(), 
                                            DataFormatter.sdf.parse(info[2].trim()), 
                                            info[3].trim(), 
                                            info[4].trim(), 
                                            info[5].trim(), 
                                            Integer.parseInt(info[6].trim()), 
                                            DataFormatter.sdf.parse(info[7].trim())
                                            )
                                        );
                    }else if(info.length==9){
                        gList.add(new Guest(info[0].trim(), 
                                            info[1].trim(), 
                                            DataFormatter.sdf.parse(info[2].trim()), 
                                            info[3].trim(), 
                                            info[4].trim(), 
                                            info[5].trim(), 
                                            Integer.parseInt(info[6].trim()), 
                                            DataFormatter.sdf.parse(info[7].trim()),
                                            info[8].trim()
                                            )
                                        );
                    }else{
                        System.out.println("Some value don't have enough data");
                    }
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File: "+file.getName()+" is missing!!!");
        }catch(Exception ex){
            System.out.println("Something bad happen!!!");
        }finally{
            try {
                br.close();
            } catch (IOException ex) {
                Logger.getLogger(GuestList.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    @Override
    public void writeTxtFile() {
        File file = new File("guestData.txt");
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(file);
            for (Guest guest : gList) {
                if(guest.getName_cotenant()==null)
                    pw.println(guest.displayInfoWithoutCotenant());
                else{
                    pw.println(guest.displayInfo());
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File: "+file.getName()+" is missing!!!");
        } finally{
            pw.close();
        }
    }
    
    public boolean isListEmpty(){
        return gList.isEmpty();
    }
    
    public void addNew(Guest guest){
        gList.add(guest);
    }
    
    public Guest searchID(String id){
        for (Guest guest : gList) 
            if(guest.getNational_ID().equalsIgnoreCase(id))
                return guest;
        return null;
    }
    
    public boolean isIdExist(String id){
        if(searchID(id) != null){
            return true;
        }
        return false;
    }
    
    public Guest searchPhone(String phone){
        for (Guest guest : gList) 
            if(guest.getPhone().equalsIgnoreCase(phone))
                return guest;
        return null;
    }
    
    public int findTheID(String id){
        return gList.indexOf(searchID(id));
    }
    
    public boolean isDuplicate(String roomID, Date date){
        for (Guest guest : gList) {
            if(guest.getRoom_ID().equalsIgnoreCase(roomID)){
                if(guest.getStart_Date().compareTo(date)<0 && guest.getEndDate().compareTo(date)>0){
                    System.out.println("Data was duplicate with another guest");
                    return true;
                }
            }
        }
        return false;
    }
    
    public void updateGuestInfo(int pos, Guest guest){
        gList.set(pos, guest);
    }
    
    public void removeGuestByID(String id){
        gList.remove(searchID(id));
    }
    
    public void displayGuestInfo(String id){
        Guest guest = searchID(id);
        if (guest == null) {
            System.out.println("Not guest found with the request ID : " + id);
        } else {
            System.out.println("----------------------------------------------------------------------");
            System.out.println("Guest information [National ID: " + id + "]");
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
        }
    }
}
