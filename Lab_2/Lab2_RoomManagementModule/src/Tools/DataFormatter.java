/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tools;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/**
 *
 * @author LENOVO
 */
public class DataFormatter {
    
    public static final String format_DayMonthYear = "dd/MM/yyyy";
    public static final String format_MonthYear = "MM/yyyy";
    public static final String format_HMDMY= "(HH:mm) dd/MM/yyyy";
    public static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    
    public static String formatName(String input){
        String [] words= input.trim().split("\\s+");
        String output="";
        for (String word : words) {
            output=output.concat(word.substring(0,1).toUpperCase().concat(word.substring(1).toLowerCase()));
        }
        return output;
    }
    
    public static String formatPrice(double price){
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("us","us"));
        return nf.format(price);
    }
}
