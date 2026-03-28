/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale;

/**
 *
 * @author LENOVO
 */
public class feastMenu implements Serializable{
    private String menuID;
    private String menuName;
    private double price;
    private String[] ingredients;

    public feastMenu() {
    }

    public feastMenu(String menuID, String menuName, double price, String[] ingredients) {
        this.menuID = menuID;
        this.menuName = menuName;
        this.price = price;
        this.ingredients = ingredients;
    }

    public String getMenuID() {
        return menuID;
    }

    public void setMenuID(String menuID) {
        this.menuID = menuID;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String[] getIngredients() {
        return ingredients;
    }

    public void setIngredients(String[] ingredients) {
        this.ingredients = ingredients;
    }

    @Override
    public String toString() {
        NumberFormat fm = NumberFormat.getCurrencyInstance(new Locale("VN"));
        String format="%-10s|%-25s|%-15s|%-30s\n";
        return String.format(format, menuID, menuName, fm.format(price), ingredients);
    }
    
    public void showInfo(){
        NumberFormat fm = NumberFormat.getCurrencyInstance(new Locale("VN"));
        String format="%-10s|%-25s|%-15s|%-30s\n";
        System.out.printf(format, menuID, menuName, fm.format(price), ingredients );
    }
    
}
