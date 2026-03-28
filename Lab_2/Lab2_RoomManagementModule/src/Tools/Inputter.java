/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tools;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
import java.util.function.Function;
/**
 *
 * @author LENOVO
 */
public class Inputter {
    
    static Scanner sc = new Scanner(System.in);
    
    public static int inputNumber(String msg, String err){
        int n;
        do {            
            try {
                System.out.print(msg);
                n=Integer.parseInt(sc.nextLine());
                return n;
            } catch (Exception e) {
                System.out.println(err);
            }
        } while (true);
    }
    
    public static double inputDoubleNumber(String msg, String err){
        double n;
        do {            
            try {
                System.out.print(msg);
                n=Double.parseDouble(sc.nextLine());
                return n;
            } catch (Exception e) {
                System.out.println(err);
            }
        } while (true);
    }
    
    public static int inputPositiveNumber(String msg, String err){
        int n;
        do {            
            try {
                n=inputNumber(msg, err);
                if(n>=0){
                    return n;
                }else{
                    System.out.println("Number must be large than 0");
                    throw new Exception();
                }
            } catch (Exception e) {
                System.out.println(err);
            }
        } while (true);
    }
    
    public static int inputNumberLargerThan(String msg, String err, int min){
        int n;
        do {            
            try {
                n=inputNumber(msg, err);
                if(n>min){
                    return n;
                }else{
                    System.out.println("Number out of range");
                    throw new Exception();
                }
            } catch (Exception e) {
                System.out.println(err);
            }
        } while (true);
    }
    
    public static int inputNumberSmallerThan(String msg, String err, int max){
        int n;
        do {            
            try {
                n=inputNumber(msg, err);
                if(n<max){
                    return n;
                }else{
                    System.out.println("Number out of range");
                    throw new Exception();
                }
            } catch (Exception e) {
                System.out.println(err);
            }
        } while (true);
    }
    
    public static int inputRangeNumber(String msg, String err, int min, int max){
        int n;
        do {            
            try {
                n=inputNumber(msg, err);
                if(n>min && n<max){
                    return n;
                }else{
                    System.out.println("Number out of range");
                    throw new Exception();
                }
            } catch (Exception e) {
                System.out.println(err);
            }
        } while (true);
    }
    
    
    
    public static String inputString(String mess, String err){
        String input="";
        do {            
            try {
                System.out.print(mess);
                input=sc.nextLine();
                System.out.println("");
                return input;
            } catch (Exception e) {
                System.out.println(err);
                
            }
        } while (true);
    }
    
    
    
    public static String inputString(String mess, String err, String regex){
        String input="";
        do {            
            try {
                System.out.print(mess);
                input=sc.nextLine();
                if(Regex.isValid(input, regex)){
                    if(Regex.isValid(input, Regex.regex_Name)){
                        return formatName(input);
                    }
                    if(Regex.isValid(input, Regex.regex_Phone)){
                        return formatPhone(input);
                    }
                    return input;
                }else{
                    throw new Exception();
                }
            }catch(NullPointerException e){
                System.out.println("Can't be empty value!!!");
            } catch (Exception e) {
                System.out.println(err);
                System.out.println("");
            }
        } while (true);
    }
    
    public static String inputUniqueString(String mess, String err, String regex, 
            Function<String, Boolean> existValue){
        String input="";            
        do {            
            input=inputString(mess, err, regex);
            if(existValue.apply(input)){
                return input;
            }else{
                System.out.println("Value is already exist!!!");
            }
        }while (true);
    }
        
    public static Date inputDate(String mess, String err, String format_Date){
        SimpleDateFormat sdf = new SimpleDateFormat(format_Date);
        do {
            try {
                sdf.setLenient(false);
                return sdf.parse(inputString(mess, err).trim());
            } catch (ParseException e) {
                System.out.println("Format is invalid!!!");
            }
        } while (true);
    }
    
    public static String inputStrDate(String mess, String err, String format_Date){
        SimpleDateFormat sdf = new SimpleDateFormat(format_Date);
        do {
            try{
                sdf.setLenient(false);
                Date date = sdf.parse(inputString(mess, err));
                return sdf.format(date);
            }catch(Exception ex){
                System.out.println(err);
            }
        } while (true);
    }
    
    private static String formatName(String name){
        String[] words=name.trim().split("\\s+");
        if(words.length==0){
            System.out.println("This name is empty");
        }
        StringBuilder cap= new StringBuilder();
        for (String word : words) {
            cap.append(word.substring(0,1).toUpperCase())
                .append(word.substring(1).toLowerCase())
                .append(" ");
        }
        return cap.toString().trim();
    }
    
    public static String formatPhone(String phone){
        String format="(+84) %s";
        return String.format(format, phone);
    }
}
