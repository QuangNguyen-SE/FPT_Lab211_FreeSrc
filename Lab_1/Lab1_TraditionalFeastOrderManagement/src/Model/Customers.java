/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author LENOVO
 */
public class Customers implements Comparable<Customers>, Serializable{
    private String customerID;
    private String customerName;
    private String customerPhone;
    private String customerEmail;

    public Customers() {
        
    }

    public Customers(String customerID, String customerName, String customerPhone, String customerEmail) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.customerEmail = customerEmail;
    }

    public String getCustomerID() {
        return customerID;
    }
    
    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getCustomerPhone() {
        return customerPhone;
    }
    
    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }   
    
    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomersEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }
    
    @Override
    public String toString() {
        String format="%-10s|%-25s|%-20s|%-30s";
        return String.format(format, customerID, customerName, customerPhone, customerEmail);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 13 * hash + Objects.hashCode(this.customerID);
        hash = 13 * hash + Objects.hashCode(this.customerPhone);
        hash = 13 * hash + Objects.hashCode(this.customerEmail);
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
        final Customers other = (Customers) obj;
        if (!Objects.equals(this.customerID, other.customerID)) {
            return false;
        }
        if (!Objects.equals(this.customerPhone, other.customerPhone)) {
            return false;
        }
        return Objects.equals(this.customerEmail, other.customerEmail);
    }

    @Override
    public int compareTo(Customers that) {
        return this.getCustomerID().compareTo(that.customerID);
    }
    
    
}
