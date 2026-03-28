/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Tools.Inputter;

/**
 *
 * @author LENOVO
 */
public class menuView {
    
    public static void printMenu(Object[] object){
        System.out.println("--------------MENU--------------");
        for (Object obj : object) {
            System.out.println(obj);
        }
        System.out.println("--------------------------------");
    }
    
    public static int getNumberChoice(Object[] object){
        printMenu(object);
        System.out.println("------Choice------");
        return Inputter.inputPositiveNumber("Enter your choice here: ", "Pls enter positive number!!!");
    }
    
    public static String get_Charater_Choice(Object[] object){
        printMenu(object);
        System.out.println("------Choice------");
        return Inputter.inputString("Enter your choice here: ", "Please enter like as menu bar");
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
