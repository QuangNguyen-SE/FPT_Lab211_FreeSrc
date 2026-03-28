/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Tools;

import java.util.Locale;
import java.util.Scanner;
import java.util.regex.*;
import java.text.NumberFormat;


public class ValidInput {
    static Locale lc = new Locale("Vn", "vn");
    static Scanner sc=new Scanner(System.in);
    
    
    public static boolean isEmptyString(String str){
        if(str.length()==0){
            return true;
        }
        return false;
    }
//--------------------------------------------------------------//
// VALID NUMBER //
    
// END VALID NUMBER //
//--------------------------------------------------------------//
// VALID NAME //
    public static String inputName(String msg, String err){
        String name;
        String regex=".*\\d.*";
        do {            
            try {
                System.out.println(msg);
                name=sc.nextLine();
                if(isEmptyString(name)){
                    throw new NullPointerException();
                }
                if(!name.matches(regex)){
                    return formatName(name);
                }else{
                    throw new Exception();
                }
            }catch(NullPointerException e){
                System.out.println("Name can't be empty");
            }catch (Exception e){
                System.out.println(err);
            }
        } while (true);
    }
    private static String formatName(String name){
        String[] words=name.trim().split("\\s+");
        StringBuilder cap= new StringBuilder();
        for (String word : words) {
            cap.append(word.substring(0,1).toUpperCase())
                .append(word.substring(1).toLowerCase())
                .append(" ");
        }
        return cap.toString().trim();
    }
// END VALID NAME //
//-----------------------------------------------------------//
// VALID idCustomer //    
    public static String inputIdCustomer(String msg){
        
        String id;
        String regex="^[CGK]\\d{4,}$";
        System.out.println("--------NOTICE-------");
        System.out.println("The code should be one of these example pattern: ");
        System.out.println("Id must start at one of three letters [C|G|K] and atleast 4 digit behind");
        System.out.println("Example ID valid: C0123 or K1234");
        System.out.println("---------------------");
        
        do{
            try {
                System.out.println(msg);
                id=sc.nextLine();
                if(id.matches(regex)){
                    return id;
                }
                else{
                    throw new Exception();
                }
            }catch (Exception e) {
                System.out.println("This id is not valid");
            }
        }while(true);
    }


//END VALID CODE
//----------------------------------------------------------//
// PHONE VALID //
    public static String inputPhone(String msg){
        String phone="";
        String regexNumber="^0\\d{9}$";
        //X-XXX-XXX-XXX
        do {            
            try{
                System.out.println(msg);
                phone=sc.nextLine();
                if(phone.matches(regexNumber)){
                    return formatPhone(phone);
                }else{
                    throw new Exception();
                }
            }catch(Exception ex){
                System.out.println("Phone just number and only contain 10-digit!!!");
            }
        } while (true);
    }
    
    public static String formatPhone(String phone){
        String format="(+84) %s";
        return String.format(format, phone);
    }
//END PHONE VALID//
//--------------------------------------------------------//
//EMAIL VALID//
    public static String inputEmail(String msg){
        String email="";
        String regex="^[A-Za-z0-9-_.+]+@[A-Za-z0-9-_.+]+\\.[A-Za-z]{2,}$";
        do {            
            try {
                System.out.println(msg);
                email=sc.nextLine();
                if(email.matches(regex))
                    return email;
                else
                    throw new Exception();
            } catch (Exception e) {
                System.out.println("Email is not valid");
            }
        } while (true);
    }
//END EMAIL VALID//
//-------------------------------------------------------//

    public static int inputNumber(String enter_your_choice_here_, String pls_enter_positive_number) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
