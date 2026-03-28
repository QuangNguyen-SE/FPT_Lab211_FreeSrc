/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tools;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Scanner;

public class checkValidInput {
    
    public static final String regex_Customer_ID="^[CKG]\\d{4,}$";
    public static final String regex_Email="^[A-Za-z0-9-_+.]+@[A-Za-z0-9]+\\.[A-Za-z]{2,}$";
    public static final String regex_Name="^[A-Za-z\\s]{2,25}$";
    public static final String regex_Phone="^0\\d{9}$";
    public static final SimpleDateFormat sdf = new SimpleDateFormat("(HH:mm) dd/MM/yyyy");
    
    public static boolean isValid(String stringPattern, String regex){
        return stringPattern.matches(regex);
    }
}
