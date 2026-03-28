/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.model;

import java.io.Serializable;
import java.util.Date;

public class FeastOrder implements Serializable{
    private int orderID;
    private Date eventDate;
    private String customerID;
    private String setMenuID;
    private int numberOfTable;
    private int totalOfPrice;

    public FeastOrder() {
    }

    public FeastOrder(int orderID, Date eventDate, String customerID, String setMenuID, int numberOfTable, int totalOfPrice) {
        this.orderID = orderID;
        this.eventDate = eventDate;
        this.customerID = customerID;
        this.setMenuID = setMenuID;
        this.numberOfTable = numberOfTable;
        this.totalOfPrice = totalOfPrice;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    public String getCustomerID() {
        return customerID;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public String getSetMenuID() {
        return setMenuID;
    }

    public void setSetMenuID(String setMenuID) {
        this.setMenuID = setMenuID;
    }

    public int getNumberOfTable() {
        return numberOfTable;
    }

    public void setNumberOfTable(int numberOfTable) {
        this.numberOfTable = numberOfTable;
    }

    public int getTotalOfPrice() {
        return totalOfPrice;
    }

    public void setTotalOfPrice(int totalOfPrice) {
        this.totalOfPrice = totalOfPrice;
    }

    @Override
    public String toString() {
        return "Order{" + "orderID=" + orderID + ", eventDate=" + eventDate + ", customerID=" + customerID + ", setMenuID=" + setMenuID + ", numberOfTable=" + numberOfTable + ", totalOfPrice=" + totalOfPrice + '}';
    }

    

    
    
    
}
