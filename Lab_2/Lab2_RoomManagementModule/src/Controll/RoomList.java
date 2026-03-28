/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controll;

import Models.Guest;
import Models.Room;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author LENOVO
 */
public class RoomList implements FileIO{
    
    ArrayList<Room> rList;
    
    public RoomList() {
        rList = new ArrayList<>();
    }

    public RoomList(ArrayList<Room> rList) {
        this.rList = rList;
    }
    
    
    @Override
    public void readTxtFile() {
        File file = new File("Active_Room_List.txt");
        BufferedReader br = null;
        int numberOfLine = 0;
        int fail=0;
        int success=0;
        try {
            br = new BufferedReader(new FileReader(file));
            while(br.ready()){
                String line = br.readLine();
                if(line.length()==0){
                    continue;
                }
                String [] info = line.split(";");
                numberOfLine++;
                if(info.length == 6){
                    if(is_ID_Room_Exist(info[0])){
                        System.out.println("Some data has exist ID in line: "+numberOfLine+"!!!");
                        fail++;
                    }else{
                        rList.add(new Room(
                            info[0].trim(), 
                            info[1].trim(), 
                            info[2].trim(), 
                            Double.parseDouble(info[3].trim()), 
                            Integer.parseInt(info[4].trim()), 
                            info[5].trim().split(",")
                            )
                        );
                        success++;
                    }
                }else{
                    System.out.println("Some data is incorrect format in line: "+numberOfLine+"!!!");
                    fail++;
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("File \""+file.getName()+"\" is missing!!!");
            ex.printStackTrace();
            System.out.println("---------------------------------\n");
        } catch (IOException ex) {
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("File is can't read for some reason pls check format!!!");
            ex.printStackTrace();
            System.out.println("---------------------------------\n");
        } catch (Exception ex){
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Something bad happen in file: "+file.getName()+"!!!");
            System.out.println("---------------------------------\n");
        }
        System.out.println("\n-----------Result Announcement----------");
        System.out.println(success+" rooms successfully loaded");
        System.out.println(fail+" entries failed");
        System.out.println("----------------------------------------\n");
    }
    
    @Override
    public void writeTxtFile() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public boolean isListEmpty(){
        return rList.isEmpty();
    }
    
    public boolean is_ID_Room_Exist(String id){
        for (Room room : rList) {
            if(room.getRoomID().equals(id))
                return true;
        }
        return false;
    }
    
    public void addNew(Room room){
        rList.add(room);
    }
    
    public Room searchRoomID(String id){
        for (Room room : rList) 
            if(room.getRoomID().equalsIgnoreCase(id))
                return room;
        return null;
    }
    public void displayRoomList(){
        System.out.println("-------+"+
                "---------------------+"+
                "----------+"+
                "--------+"+
                "-----------+"+
                "--------------------"
        );
        String header = "%-7s| %-20s| %-9s| %-7s| %-10s| %-15s";
        String body = "%-7s| %-20s| %-9s| %-7s| %-10s| ";
        System.out.println(String.format(header, 
                "RoomID",
                "RoomName",
                "Type",
                "Rate",
                "Capacity",
                "Furniture"
            )
        );
        System.out.println("-------+"+
                "---------------------+"+
                "----------+"+
                "--------+"+
                "-----------+"+
                "--------------------"
        );
        for (Room room : rList) {
            System.out.print(String.format(body, 
                    room.getRoomID(),
                    room.getRoomName(),
                    room.getRoomType(),
                    room.getDailyRate(),
                    room.getCapacity()
                    )
            );
            for (String furniture : room.getFurnitureDescription()) {
                System.out.print(furniture+",");
            }
            System.out.println("");
        }
    }
    
    public void deleteAll(){
        rList.clear();
    }
}
