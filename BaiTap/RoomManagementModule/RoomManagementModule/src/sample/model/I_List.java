/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.model;


public interface I_List {
   void importRoomData();
   void displayRoomList();
   void enterGuest();
   void updateGuest();
   void searchGuest();
   void listVacantRooms();
   void deleteGuest();
   void monthlyRevenueReport();
   void revenueReport();
   void loadDataFromFile();
   void saveDataToFile();
}
