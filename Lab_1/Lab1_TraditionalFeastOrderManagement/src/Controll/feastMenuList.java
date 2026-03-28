/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controll;

import Model.feastMenu;
import Tools.DataFormatter;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

/**
 *
 * @author LENOVO
 */
public class feastMenuList implements FileFile {

    ArrayList<feastMenu> fmList;

    public feastMenuList() {
        fmList = new ArrayList<>();
    }

    public feastMenuList(ArrayList<feastMenu> fmList) {
        this.fmList = fmList;
    }
    
    public boolean isListEmpty(){
        return fmList.isEmpty();
    }
    
    public double searchPrice(String id){
        for (feastMenu menu : fmList) {
            if (menu.getMenuID().equalsIgnoreCase(id)) {
                return menu.getPrice();
            }
        }
        return 0;
    }
    
    
    @Override
    public void readFromFile() {
        File file = new File("FeastMenu.csv");
        if (file.exists()) {
            try {
                FileReader fr = new FileReader(file);
                BufferedReader br = new BufferedReader(fr);
                String line = "";
                line = br.readLine();
                while (br.ready()) {
                    line = br.readLine();
                    String menuFeast[] = line.trim().split(",");
                    String menuID = menuFeast[0].trim();
                    String menuName = menuFeast[1].trim();
                    double price = Double.parseDouble(menuFeast[2].trim());
                    String[] ingredients = menuFeast[3].trim().split("#");
                    addToList(new feastMenu(menuID, menuName, price, ingredients));
                }
            } catch (FileNotFoundException ex) {
                System.out.println("File is missing !!!");
                System.out.println("Check the file name: " + file.getName());
            } catch (IOException ex) {
                System.out.println("Can't read this file !!!");
            }
            if (fmList.isEmpty()) {
                System.out.println("List is empty right now!!!");
            }
        } else {
            sortByPrice();
        }
    }

    @Override
    public void writeToFile() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void addToList(feastMenu value) {
        fmList.add(value);
    }

    public void sortByPrice() {
        Collections.sort(fmList,
                new Comparator<feastMenu>() {
            @Override
            public int compare(feastMenu o1, feastMenu o2) {
                return (int) (o1.getPrice() - o2.getPrice());
            }
        });
    }

    public feastMenu findTheId(String id) {
        for (feastMenu menu : fmList) {
            if (menu.getMenuID().equalsIgnoreCase(id)) {
                return menu;
            }
        }
        return null;
    }

    public boolean isIdExist(String id) {
        return fmList.contains(findTheId(id));
    }

    public void displayFmList() {
        System.out.println("-----------------------------------------------");
        System.out.println("List of Set Menus for ordering party: ");
        System.out.println("-----------------------------------------------");
        for (feastMenu fm : fmList) {
            System.out.println("Code      : " + fm.getMenuID());
            System.out.println("Name      : " + fm.getMenuName());
            System.out.println("Price     : " + DataFormatter.formatPrice(fm.getPrice()));
            System.out.println("Ingredient: ");
            for (String ingredient : fm.getIngredients()) {
                System.out.println(ingredient);
            }
            System.out.println("-----------------------------------------------");
        }
    }
}
