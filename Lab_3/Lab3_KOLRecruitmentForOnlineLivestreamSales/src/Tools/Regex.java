/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tools;

import java.text.SimpleDateFormat;

/**
 *
 * @author LENOVO
 */
public class Regex {
    
    public static final String regex_Name="^[A-Za-z\\s]{2,25}$";
    public static final String regex_Phone="^0\\d{9}$";
    public static final String regex_NationalID="^\\d{12}$";
    public static final String regex_RoomID="^[R|r]\\d{3}$";
    
    public static boolean isValid(String stringPattern, String regex){
        return stringPattern.matches(regex);
    }
    
}
