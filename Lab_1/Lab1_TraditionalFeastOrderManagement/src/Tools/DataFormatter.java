/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tools;

import java.text.NumberFormat;
import java.util.Locale;

/**
 *
 * @author LENOVO
 */
public class DataFormatter {
    
    public static String formatName(String input){
        String [] words= input.trim().split("\\s+");
        String output="";
        for (String word : words) {
            output=output.concat(word.substring(0,1).toUpperCase().concat(word.substring(1).toLowerCase()));
        }
        return output;
    }
    
    public static String formatPrice(double price){
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("vn","vn"));
        return nf.format(price);
    }
}
