/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;
import Tools.*;

/**
 *
 * @author LENOVO
 */
public class menuView {
    
    public static void printMenu(Object[] obj){
        System.out.println("--------------MENU--------------");
        for (Object object : obj) {
            System.out.println(object);
        }
    }
    
    public static int getChoice(Object[] obj){
        printMenu(obj);
        System.out.println("------Choice------");
        return Inputter.inputPositiveNumber("Enter your choice here: ", "Pls enter positive number!!!");
    }
    
    public static boolean askingChoice(String mess){
        String choice="";
        String yes="Y", no="N";
        do {            
            System.out.println("---------------------------------");
            System.out.println(mess);
            System.out.println("Y: yes | N: no");
            System.out.println("---------------------------------");
            choice=Inputter.inputString("Types your answer here: ", "Don't types number");
            if(choice.equalsIgnoreCase(yes)){
                return true;
            }else if(choice.equalsIgnoreCase(no)){
                return false;
            }else{
                System.out.println("--------------NOTICE-------------");
                System.out.println("Answer MUST BE \"Y|N\"!!!");
            }
        } while (true);
    }
}
