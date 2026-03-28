/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.view;

import sample.controllers.GuestList;
import sample.controllers.Menu;
import sample.model.I_List;
import sample.model.I_Menu;

public class Main {
    public static void main(String[] args) {
        I_Menu menu = new Menu("Room Management Module.");
        menu.addNewOption("             1. Import Room Data from Text File.");
        menu.addNewOption("             2. Display Available Room List.");
        menu.addNewOption("             3. Enter Guest Information.");
        menu.addNewOption("             4. Update Guest Stay Information.");
        menu.addNewOption("             5. Search Guest by National ID.");
        menu.addNewOption("             6. Delete Guest REservation Before Arrival.");
        menu.addNewOption("             7. List Vacant Rooms.");
        menu.addNewOption("             8. Monthly Revenue Report.");
        menu.addNewOption("             9. Revenue Report by Room Type.");
        menu.addNewOption("            10. Save Guest Information.");
        menu.addNewOption("            11. Exit.");

        I_List controller = new GuestList();
        controller.loadDataFromFile();
        int choice;
        do {
            menu.printMenu();
            choice = menu.getChoice();
            switch (choice) {
                case 1:
                    controller.importRoomData();
                    break;
                case 2:
                    controller.displayRoomList();
                    break;
                case 3:
                    controller.enterGuest();
                    break;
                case 4:
                    controller.updateGuest();
                    break;
                case 5:
                    controller.searchGuest();
                    break;
                case 6:
                    controller.deleteGuest();
                    break;
                case 7:
                    controller.listVacantRooms();
                    break;
                case 8:
                    controller.monthlyRevenueReport();
                    break;
                case 9:
                    controller.revenueReport();
                    break;
                case 10:
                    controller.saveDataToFile();
                    break;
                case 11:
                    break;
            }
        } while (choice != 11);
    }
}
