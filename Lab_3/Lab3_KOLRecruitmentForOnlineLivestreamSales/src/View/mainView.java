/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

/**
 *
 * @author LENOVO
 */
public class mainView {
    public static void main(String[] args) {
        String[] menuOption={
            "1. New Registration",
            "2. Update Registration Information",
            "3. Display Registered List",
            "4. Delete Registration Information",
            "5. Search KOLs by Name",
            "6. Filter Data by Category",
            "7. Statistics of Registration Numbers by Platform",
            "8. Save Data to File",
            "9. Exit the Program"
        };
        
        do {            
            int choice = menuView.getNumberChoice(menuOption);
            switch (choice) {
                case 1:{
                    
                    break;
                }
                case 2:{
                    
                    break;
                }
                case 3:{
                    
                    break;
                }
                case 4:{
                    
                    break;
                }
                case 5:{
                    
                    break;
                }
                case 6:{
                    
                    break;
                }
                case 7:{
                    
                    break;
                }
                case 8:{
                    
                    break;
                }
                case 9:{
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("App closing successfully....!!!");
                    System.out.println("---------------------------------\n");
                    return;
                }
                default:
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("Choose again and read carefully !!!");
                    System.out.println("---------------------------------\n");
            }//switch
        } while (true);
    }
}
