/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package View;
import Controll.ListController;
import Controll.CustomerList;
/**
 *
 * @author LENOVO
 */
public class mainView {
    
    public static void main(String[] args) {
        String [] option={
        "0. Quit App.\n"+    
        "1. Register customers.\n" +
        "2. Update customer information.\n" +
        "3. Search for customer information by name.\n" +
        "4. Display feast menus.\n" +
        "5. Place a feast order.\n" +
        "6. Update order information.\n"+
        "7. Save data to file.\n" +
        "8. Display Customer list or Order list.\n"+
        "9. Display phone of customer.\n"
        };
        
        ListController listController = new ListController();
        listController.loadDataFile();
        
        do{
            int choice=menuView.getChoice(option);
        
            switch(choice){
                case 0:{
                    System.out.println("EXIT SUCCESSFULLY!!!");
                    return;
                }
                case 1:{
                    listController.register_new_Customer();
                    break;
                }
                case 2:{
                    listController.update_information_Customer();
                    break;
                }
                case 3:{
                    String[] menu ={"0. Back to main menu.\n"
                                    +"1.Search partial-name.\n"
                                    +"2.Search full-name.\n"
                    };
                    int n=menuView.getChoice(menu);
                    switch(n){
                        case 0:{
                            System.out.println("Returning to main menu");
                            break;
                        }
                        case 1:{
                            listController.search_PartialName_Customer();
                            break;
                        }
                        case 2:{
                            listController.search_FullName_Customer();
                            break;
                        }
                        default:{
                            System.out.println("Choose again");
                        }
                    };
                    break;
                }   
                case 4:{
                    listController.display_Feast_Menu();
                    break;
                }
                case 5:{
                    listController.place_A_Feast_Order();
                    break;
                }
                case 6:{
                    listController.update_information_Order();
                    break;
                }
                case 7:{
                    listController.save_to_File();
                    break;
                }
                case 8:{
                    String[] menu ={"0. Back to main menu.\n"
                                    +"1.Customer List.\n"
                                    +"2.Order List.\n"
                    };
                    int n=menuView.getChoice(menu);
                    switch(n){
                        case 0:{
                            System.out.println("Returning to main menu");
                            break;
                        }
                        case 1:{
                            listController.displayCustomerList();
                            break;
                        }
                        case 2:{
                            listController.displayOrderList();
                            break;
                        }
                        default:{
                            System.out.println("Choose again");
                        }
                    };
                    break;
                }
                case 9:{
                    listController.findThePhoneNumber();
                    break;
                }
                default:{
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("CHOOSE AGAIN AND READ CAREFULLY....!!!");
                    System.out.println("---------------------------------\n");
                }
            }
        }while(true);
    }
    
}
