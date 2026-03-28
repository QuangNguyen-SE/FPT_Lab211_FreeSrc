/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controll.ListController;

/**
 *
 * @author LENOVO
 */
public class mainView {
    public static void main(String[] args) {
        String[] menuOption={
            "0. Close app",
            "1. Import Room Data from Text File",
            "2. Display Available Room List",
            "3. Enter Guest Information",
            "4. Update Guest Stay Information",
            "5. Search Guest by National ID",
            "6. Delete Guest Reservation Before Arrival",
            "7. List Vacant Rooms",
            "8. Monthly Revenue Report",
            "9. Revenue Report by Room Type",
            "10. Save Guest Information",
            "11. Show guest list"
        };
        
        ListController listController = new ListController();
        listController.loadData();
        do {            
            int choice = menuView.getNumberChoice(menuOption);
            switch (choice) {
                case 0:{
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("App closing successfully....!!!");
                    System.out.println("---------------------------------\n");
                    return;
                }
                case 1:{
                    listController.load_Room_List();
                    break;
                }
                case 2:{
                    listController.display_Room_Available();
                    break;
                }
                case 3:{
                    listController.registration_Guest();
                    break;
                }
                case 4:{
                    listController.update_GuestStayInformations();
                    break;
                }
                case 5:{
                    listController.search_Guest();
                    break;
                }
                case 6:{
                    listController.delete_Guest();
                    break;
                }
                case 7:{
                    listController.display_VacantRoomList();
                    break;
                }
                case 8:{
                    listController.monthlyRevenueReport();
                    break;
                }
                case 9:{
                    listController.revenueReportByRoomType();
                    break;
                }
                case 10:{
                    listController.saveData();
                    break;
                }
                case 11:{
                    listController.showGuestList();
                    break;
                }
                case 12:{
                    break;
                }
                default:
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("Choose again and read carefully !!!");
                    System.out.println("---------------------------------\n");
            }//switch
        } while (true);
    }
}
