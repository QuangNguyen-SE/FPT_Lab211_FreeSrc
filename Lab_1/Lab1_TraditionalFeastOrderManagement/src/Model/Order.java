/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import Tools.checkValidInput;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

/**
 *
 * @author LENOVO
 */
public class Order implements Serializable {

    private String orderID;
    private Date eventDate;
    private String customerId;
    private String menuId;
    private int numOfTables;

    public Order() {
    }

    private String generateOrderID() {
        Date date = new Date();
        SimpleDateFormat dformat = new SimpleDateFormat("yyyyMMddhhmmss");
        return dformat.format(date);
    }
    
    
    public Order(String orderID, Date eventDate, String customerId, String menuId, int numOfTables) {
        this.orderID = orderID;
        this.eventDate = eventDate;
        this.customerId = customerId;
        this.menuId = menuId;
        this.numOfTables = numOfTables;
    }

    public Order(Date eventDate, String customerId, String menuId, int numOfTables) {
        this.orderID = generateOrderID();
        this.eventDate = eventDate;
        this.customerId = customerId;
        this.menuId = menuId;
        this.numOfTables = numOfTables;
    }
    
    

    public String getOrderID() {
        return orderID;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public int getNumOfTables() {
        return numOfTables;
    }

    public void setNumOfTables(int numOfTables) {
        this.numOfTables = numOfTables;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    @Override
    public String toString() {
        String format = "%-15s|%-20s|%-15s|%-15s|%-10d";
        //                 ID |Date | cus |menu |
        return String.format(format, orderID, checkValidInput.sdf.format(eventDate), customerId, menuId, numOfTables);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.orderID);
        hash = 79 * hash + Objects.hashCode(this.customerId);
        hash = 79 * hash + Objects.hashCode(this.menuId);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Order other = (Order) obj;
        if (!Objects.equals(this.orderID, other.orderID)) {
            return false;
        }
        if (!Objects.equals(this.customerId, other.customerId)) {
            return false;
        }
        return Objects.equals(this.menuId, other.menuId);
    }

}
