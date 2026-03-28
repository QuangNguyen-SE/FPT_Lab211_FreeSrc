/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.view;

import sample.controllers.OrderList;
import sample.controllers.Menu;
import sample.model.I_List;
import sample.model.I_Menu;

public class TraditionalFeastManagement {
    public static void main(String[] args) {
        I_Menu menu = new Menu("Traditional Feast Order Management.");
        menu.addMenu("             1. Register customers.");
        menu.addMenu("             2. Update customer information.");
        menu.addMenu("             3. Search for customer information by name.");
        menu.addMenu("             4. Display feast menus.");
        menu.addMenu("             5. Place a feast order.");
        menu.addMenu("             6. Update order information.");
        menu.addMenu("             7. Save data to file.");
        menu.addMenu("             8. Display Customer or Order lists.");
        menu.addMenu("             9. Exit the Program.");

        I_List cumtomerList = new OrderList();
        cumtomerList.loadDataFromFile();

        int choice;
        do {
            menu.printMenu();
            choice = menu.getChoice();
            switch (choice) {
                case 1:
                    cumtomerList.registerACustomer();
                    break;
                case 2:
                    cumtomerList.updateACustomer();
                    break;
                case 3:
                    cumtomerList.searchCustomters();
                    break;
                case 4:
                    cumtomerList.displayFeastMenu();
                    break;
                case 5:
                    cumtomerList.placeAFeastOrder();
                    break;
                case 6:
                    cumtomerList.updateAnOrder();
                    break;
                case 7:
                    cumtomerList.saveDataToFile();
                    break;
                case 8:
                    cumtomerList.displayDataLists();
                    break;
                case 9:
                    System.out.println("Exist!");
                    break;
            }
        } while (choice != 9);
    }
}
