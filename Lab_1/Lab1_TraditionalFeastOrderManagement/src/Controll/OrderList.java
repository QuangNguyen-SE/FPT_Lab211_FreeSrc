/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controll;

import Model.Order;
import Model.feastMenu;
import Tools.DataFormatter;
import Tools.checkValidInput;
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
import javax.annotation.Generated;

/**
 *
 * @author LENOVO
 */
public class OrderList implements Managements<Order>, FileFile {

    ArrayList<Order> oList;

    public OrderList() {
        oList = new ArrayList<>();
    }

    public OrderList(ArrayList<Order> oList) {
        this.oList = oList;
    }
    
    public void table_Order_List(feastMenuList fmList){
        String header = "%-15s|%-20s|%-15s|%-15s|%-15s|%-10s|%-15s";
        String format = "%-15s|%-20s|%-15s|%-15s|%-15s|%-10d|%-15s";
        //                 ID |Date |cusID|Menu |Price|table|cost
        System.out.println("\n-------------------------------------"
                            + "------------------------------------"
                            + "-------------------------------------");
        System.out.println(String.format(header,"ID",
                                                "Event Date",
                                                "Customer ID",
                                                "Set of menu",
                                                "Price",
                                                "Tables",
                                                "Cost"
                                                )); 
        System.out.println("-------------------------------------"
                            + "------------------------------------"
                            + "-------------------------------------");
        for (Order order : oList) {
            System.out.println(String.format(format,    
                    order.getOrderID(),
                    checkValidInput.sdf.format(order.getEventDate()),
                    order.getCustomerId(),
                    order.getMenuId(),
                    DataFormatter.formatPrice(fmList.searchPrice(order.getMenuId())),
                    order.getNumOfTables(),
                    DataFormatter.formatPrice(fmList.searchPrice(order.getMenuId())*(double)order.getNumOfTables())
                                                )); 
        }
        System.out.println("-------------------------------------"
                            + "------------------------------------"
                            + "-------------------------------------\n");
    }
    
    @Override
    public void displayList() {
        for (Order order : oList) {
            System.out.println(order);
        }
    }

    @Override
    public boolean isListEmpty() {
        return oList.isEmpty();
    }

    @Override
    public int listSize() {
        return oList.size();
    }

    @Override
    public void addNew(Order value) {
        oList.add(value);
    }

    @Override
    public Order searchById(String id) {
        for (Order order : oList) {
            if(order.getOrderID().equalsIgnoreCase(id))
                return order;
        }
        return null;
    }
    
    public boolean isIdExist(String id) {
        for (Order order : oList) {
            if(order.getOrderID().equalsIgnoreCase(id))
                return true;
        }
        return false;
    }
    
    public Order searchOrder(String customerID, String menuID, Date date){
        for (Order order : oList) {
            if (order.getCustomerId().equalsIgnoreCase(customerID)
                    && order.getMenuId().equalsIgnoreCase(menuID)
                    && order.getEventDate().compareTo(date) == 0);
            return order;
        }
        return null;
    }
        
    public int findTheId(String id){
        return oList.indexOf(id);
    }
    
    @Override
    public void updateInformation(int pos, Order value) {
        oList.set(pos, value);
    }
    
    @Override
    public void deleteById(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void deleteAll() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public boolean checkDuplicate(String customerID, String menuID, Date date) {
        for (Order order : oList) {
            if (order.getCustomerId().equalsIgnoreCase(customerID) 
                    && order.getMenuId().equalsIgnoreCase(menuID)
                    && order.getEventDate().compareTo(date) == 0)
            return true;
        }
        return false;
    }
    
    @Override
    public void readFromFile() {
        File file = new File("OrderTxtData.txt");
        FileReader fr = null;
        BufferedReader br = null;
        if (file.exists()) {
            try {
                fr = new FileReader(file);
                br = new BufferedReader(fr);
                while (br.ready()) {
                    String line = br.readLine();
                    if(line == null){
                        break;
                    }else{
                        String[] info = line.trim().split("\\|");
                        if(info.length == 5){
                            addNew(new Order(info[0].trim(), 
                                    checkValidInput.sdf.parse(info[1].trim()), 
                                    info[2].trim(),
                                    info[3].trim(),
                                    Integer.parseInt(info[4].trim())
                                    )
                            );        
                        }
                    }
                }
            } catch (FileNotFoundException ex) {
                System.out.println("File is missing !!!");
                System.out.println("Check the file name: " + file.getName());
            } catch (IOException ex) {
                System.out.println("Can't read this file !!!");
            } catch (Exception ex) {
                System.out.println("Something really bad happened: " + ex.getMessage());
            }
        }else{
            System.out.println("File is missing !!!");
            System.out.println("Check the file name: " + file.getName());
        }
    }

    @Override
    public void writeToFile() {
        File file = new File("OrderTxtData.txt");
        PrintWriter pw = null;
        try {
            pw = new PrintWriter(file);
            for (Order order : oList) {
                pw.println(order);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not found!!!");
        } catch (Exception ex) {
            System.out.println("Something bad happen in file ["+file.getName()+"]");
            ex.printStackTrace();
        } finally {
            pw.close();
        }
    }
}

    
