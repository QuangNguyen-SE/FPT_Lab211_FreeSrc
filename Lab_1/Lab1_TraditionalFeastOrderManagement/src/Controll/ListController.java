/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Controll;

import Model.Customers;
import Model.Order;
import Model.feastMenu;
import Tools.*;
import View.menuView;
import com.sun.org.apache.bcel.internal.generic.AALOAD;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.io.File;
import java.util.Date;
import jdk.nashorn.internal.runtime.regexp.joni.EncodingHelper;

public class ListController {
    
    CustomerList cuList;
    feastMenuList fmList;
    OrderList oList;

    public ListController() {
        cuList = new CustomerList();
        fmList = new feastMenuList();
        oList = new OrderList();
    }

    public ListController(CustomerList cuList, feastMenuList fmList, OrderList oList) {
        this.cuList = cuList;
        this.fmList = fmList;
        this.oList = oList;
    }
    
    public void loadDataFile(){
        cuList.readFromFile();
        fmList.readFromFile();
        oList.readFromFile();
    }
    
    private void saveToList(CustomerList list, String id, String name, String phone, String email) {
        try {
            list.addNew(new Customers(id, name, phone, email));
            list.writeToFile();
            System.out.println("......");
            System.out.println("Successfull save to list");
        } catch (Exception e) {
            System.out.println("......");
            System.out.println("Can't save to list!!!");
        }
    }
    private void saveToList(OrderList list, String customerID, String menuID, int tables, Date eventDate){
        try {
            list.addNew(new Order(eventDate, customerID, menuID, tables));
            list.writeToFile();
            System.out.println("......");
            System.out.println("Successfull save to list");
        } catch (Exception e) {
            System.out.println("......");
            System.out.println("Can't save to list!!!");
        }
    }
    
    //FUNCTION_1
    public void register_new_Customer() {
        System.out.println("----REGISTER FORM----");
        String customerID = "";
        String customerName = "";
        String customerPhone = "";
        String customerEmail = "";
        System.out.println("");
        //Input ID
        
        do {
            //ID
            System.out.println("--------------NOTICE-------------");
            System.out.println("Id must start at one of three letters [C|G|K] and atleast 4 digit behind!!!");
            System.out.println("Example ID valid: C0123 or K1234");
            System.out.println("---------------------------------");
            System.out.println("");
            customerID = Inputter.inputUniqueString("Enter ID of customer here: ", "ID is not acceptable!!!",
                    checkValidInput.regex_Customer_ID,
                    id -> cuList.searchById(id) == null
            );
            //NAME
            System.out.println("");
            System.out.println("---------------------------------");
            System.out.println("Name can't be a speacial letter neither number");
            System.out.println("---------------------------------");
            customerName = Inputter.inputString("Enter name of customer here: ",
                    "Name can't be a number or any special character",
                    checkValidInput.regex_Name
            );
            //PHONE
            System.out.println("");
            System.out.println("---------------------------------");
            System.out.println("Phone MUST HAVE exactly 10 digit and acceptable VietNam's hotline");
            System.out.println("---------------------------------");
            customerPhone = Inputter.inputUniqueString("Enter phone of Customer here: ",
                    "Phone is not acceptable!!!",
                    checkValidInput.regex_Phone,
                    phone -> cuList.searchByPhone(phone) == null
            );
            //EMAIL
            System.out.println("");
            System.out.println("---------------------------------");
            System.out.println("Email MUST HAVE ...@...");
            System.out.println("---------------------------------");
            customerEmail = Inputter.inputUniqueString("Enter email of customer here: ",
                    "Email is not valid!!!",
                    checkValidInput.regex_Email,
                    email -> cuList.searchByEmail(email) == null //lamda expression
            );
            System.out.println("");
            if (menuView.askingChoice("Do you want to save in List?")) {
                saveToList(cuList, customerID, customerName, customerPhone, customerEmail);
            }
            if (menuView.askingChoice("Do you want to continuously register a new customer?")) {
                System.out.println(" ");
            } else {
                System.out.println("\n-----------SYSTEM ALERT----------");
                System.out.println("RETURNING TO MENU....!!!");
                System.out.println("---------------------------------\n");
                break;
            }
        } while (true);
    }
    //END FUNCTION_1
    
    //FUNCTION_2
    private void save_Customer_Update(String id, String name, String phone, String email) {
        int pos = cuList.findTheId(id);
        try {
            cuList.updateInformation(pos, new Customers(id, name, phone, email));
            System.out.println("......");
            System.out.println("Successfully save new info");
        } catch (Exception e) {
            System.out.println("......");
            System.out.println("Something bad happen!!!");
            
        }
    }
    public void update_information_Customer() {
        
        if(cuList.isListEmpty()){
            System.out.println("List is empty !!!");
            return;
        }
        
        System.out.println("----UPDATE FORM----");
        
        String customerID = "";
        String customerName = "";
        String customerPhone = "";
        String customerEmail = "";
        System.out.println("");
        do{
            do {
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("Id must start at one of three letters [C|G|K] and atleast 4 digit behind!!!");
                System.out.println("Example ID valid: C0123 or K1234");
                System.out.println("---------------------------------\n");
                System.out.println("");
                customerID = Inputter.inputString("Enter ID of customer here: ", "ID is not acceptable!!!", checkValidInput.regex_Customer_ID);
                if (cuList.isIdExist(customerID)) {
                    System.out.println(cuList.searchById(customerID));
                    break;
                } else {
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("This customer doesn't exist!!!");
                    System.out.println("---------------------------------\n");
                    if (menuView.askingChoice("Do you want to try again?")) {
                        System.out.println("let's begin again!!!\n");
                    } else {
                        System.out.println("\n-----------SYSTEM ALERT----------");
                        System.out.println("RETURNING TO MENU....!!!");
                        System.out.println("---------------------------------\n");
                        return;
                    }
                }
            } while (true);

            if (menuView.askingChoice("Do you want to change name?")) {
                System.out.println("\n---------------------------------");
                System.out.println("Name can't be a speacial letter neither number");
                System.out.println("---------------------------------");
                customerName = Inputter.inputString("Enter name of customer here:",
                        "Name can't be a number or any special character",
                        checkValidInput.regex_Name
                );
                System.out.println("");
            } else {
                customerName = cuList.searchById(customerID).getCustomerName();
                System.out.println("");
            }

            if (menuView.askingChoice("Do you want to change phone?")) {
                System.out.println("---------------------------------");
                System.out.println("Phone MUST HAVE exactly 10 digit and acceptable VietNam's hotline");
                System.out.println("---------------------------------");
                customerPhone = Inputter.inputUniqueString("Enter phone of Customer here: ",
                        "Phone is not acceptable!!!",
                        checkValidInput.regex_Phone,
                        phone -> cuList.searchByPhone(phone) == null
                );
                System.out.println("");
            } else {
                customerPhone = cuList.searchById(customerID).getCustomerPhone();
                System.out.println("");
            }

            if(menuView.askingChoice("Do you want to change email?")){
                System.out.println("---------------------------------");
                System.out.println("Email MUST HAVE ...@...");
                System.out.println("---------------------------------");
                customerEmail = Inputter.inputUniqueString("Enter email of customer here: ",
                        "Email is not valid!!!",
                        checkValidInput.regex_Email,
                        email -> cuList.searchByEmail(email) == null
                );
                System.out.println("");
            }else{
                customerEmail = cuList.searchById(customerID).getCustomerEmail();
                System.out.println("");
            }
            save_Customer_Update(customerID, customerName, customerPhone, customerEmail);
            System.out.println("\n---------------------------------");
            System.out.println("Customer is updated here: ");
            System.out.println(cuList.searchById(customerID));
            System.out.println("---------------------------------\n");
        }while(menuView.askingChoice("Do you want to update another Customer?"));
    }
    //END FUNCTION_2
    
    //FUNCTION_3
    public void search_PartialName_Customer(){
        String customerName="";
        CustomerList nameList = new CustomerList();
        do {            
            System.out.println("\n---------------------------------");
            System.out.println("Name can't be a speacial letter neither number");
            System.out.println("---------------------------------");
            customerName = Inputter.inputString("Enter name of customer here:",
                    "Name can't be a number or any special character",
                    checkValidInput.regex_Name
            );
            for (Customers customers : cuList.cuList) {
                String [] word = customers.getCustomerName().trim().split("\\s+");
                if(word[word.length-1].toLowerCase().trim().indexOf(customerName.toLowerCase().trim())>=0){
                    nameList.addNew(customers);
                }
            }
            try{
                if(nameList.isListEmpty()){
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("No one matches the search criterial!!!");
                    System.out.println("---------------------------------\n");
                    return;
                }
                nameList.sortNameList();
                System.out.println("\n-----------DISPLAY LIST----------");
                nameList.display_Customer_Table_List(()->nameList.displaySearchName());
            }finally{
                nameList.deleteAll();
            }
        }while (menuView.askingChoice("Do you want to search another customer name?"));
    }
    public void search_FullName_Customer(){
        String customerName="";
        CustomerList nameList = new CustomerList();
        do {            
            System.out.println("\n---------------------------------");
            System.out.println("Name can't be a speacial letter neither number");
            System.out.println("---------------------------------");
            customerName = Inputter.inputString("Enter name of customer here:",
                    "Name can't be a number or any special character",
                    checkValidInput.regex_Name
            );
            for (Customers customers : cuList.cuList) {
                if(customers.getCustomerName().toLowerCase().indexOf(customerName.toLowerCase())>=0){
                    nameList.addNew(customers);
                }
            }
            try{
                if(nameList.isListEmpty()){
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("No one matches the search criterial!!!");
                    System.out.println("---------------------------------\n");
                    return;
                }
                nameList.sortNameList();
                System.out.println("\n-----------DISPLAY LIST----------");
                nameList.display_Customer_Table_List(()->nameList.displayList());
            }finally{
                nameList.deleteAll();
            }
        }while (menuView.askingChoice("Do you want to search another customer name?"));
    }
    //END FUNCTION_3
    
    //Function_4
    public void display_Feast_Menu(){
        if(fmList.isListEmpty()){
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Feast-Menu-List is empty !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        System.out.println("");
        fmList.displayFmList();
        System.out.println("");
    }
    //END FUNCTION_4
    
    //FUNCTION_5
    private void print_Fill_Order(Order order){
        Customers cus= cuList.searchById(order.getCustomerId());
        feastMenu fm = fmList.findTheId(order.getMenuId());
        System.out.println("\n---------------------------------");
        System.out.println("Customer order information [Order ID: " + order.getOrderID() + "]");
        System.out.println("-----------------------------------");
        System.out.println("Customer's ID    : " + cus.getCustomerID());
        System.out.println("Customer's Name  : " + cus.getCustomerName());
        System.out.println("Customer's Phone : " + cus.getCustomerPhone());
        System.out.println("Customer's Email : " + cus.getCustomerEmail());
        System.out.println("-----------------------------------------------");
        System.out.println("ID of Set Menu   : " + fm.getMenuID());
        System.out.println("Set menu name    : " + fm.getMenuName());
        System.out.println("Event date       : " + checkValidInput.sdf.format(order.getEventDate()));
        System.out.println("Number of tables : " + order.getNumOfTables());
        System.out.println("Price            : " + DataFormatter.formatPrice(fm.getPrice()));
        System.out.println("Ingredients      : ");
        for (String ingredient : fm.getIngredients()) {
            System.out.println(ingredient);
        }
        System.out.println("-----------------------------------------------");
        System.out.println("Total cost      : " + DataFormatter.formatPrice(fm.getPrice()*(double)order.getNumOfTables()));
        System.out.println("-----------------------------------------------");
        System.out.println("---------------------------------\n");
    }
    public void place_A_Feast_Order(){
        System.out.println("----REGISTER ORDER----");
        
        String customerID;
        String menuID;
        Date eventDate;
        Date currentTime = new Date();
        int numOfTables;
        
        do{
            //CUSTOMER-ID
            displayCustomerList();
            do {
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("Id must start at one of three letters [C|G|K] and atleast 4 digit behind!!!");
                System.out.println("Example ID valid: C0123 or K1234");
                System.out.println("---------------------------------\n");
                customerID = Inputter.inputString("Enter ID of customer here: ", "ID is not acceptable!!!",
                        checkValidInput.regex_Customer_ID
                );
                if (cuList.isIdExist(customerID)) {
                    System.out.println("");
                    break;
                } else {
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("This customer doesn't exist!!!");
                    System.out.println("---------------------------------\n");
                    if (menuView.askingChoice("Do you want to try again?")) {
                        System.out.println("let's begin again!!!\n");
                    } else {
                        System.out.println("\n-----------SYSTEM ALERT----------");
                        System.out.println("RETURNING TO MENU....!!!");
                        System.out.println("---------------------------------\n");
                        return;
                    }
                }
            } while (true);
            //FM-ID
            fmList.displayFmList();
            do {
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("Id must exist on list!!!");
                System.out.println("---------------------------------\n");
                menuID = Inputter.inputString("Enter ID of Feast Menu here: ", "ID is not acceptable!!!"
                );
                if (fmList.isIdExist(menuID)) {
                    System.out.println("");
                    break;
                } else {
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("This ID doesn't exist!!!");
                    System.out.println("---------------------------------\n");
                    if (menuView.askingChoice("Do you want to try again?")) {
                        System.out.println("let's begin again!!!\n");
                    } else {
                        System.out.println("\n-----------SYSTEM ALERT----------");
                        System.out.println("RETURNING TO MENU....!!!");
                        System.out.println("---------------------------------\n");
                        return;
                    }
                }
            } while (true);
            //EVENT-DATE
            do{
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("Date must exist !!!");
                System.out.println("Enter date follow this FORMAT");
                System.out.println("(hour : minutes) Date/Month/Year");
                System.out.println("---------------------------------\n");
                eventDate = Inputter.inputDate("Enter date here: ", "Date is not in valid or wrong format!!!");
                if(eventDate.compareTo(currentTime)<0){
                    System.out.println("Date must be larger than current time right now");
                }else{
                    break;
                }
            }while(true);
            
            if(oList.checkDuplicate(customerID, menuID, eventDate)){
                System.out.println("Data is duplicated");
                return;
            }
            System.out.println("\n--------------NOTICE-------------");
            System.out.println("This number of table must be LARGER THAN 0 !!!");
            System.out.println("---------------------------------\n");
            numOfTables=Inputter.inputNumberLargerThan("Enter tables here: ", "This number is not acceptable", 0);
            
            if(menuView.askingChoice("Do you want to save this ORDER?")){
                saveToList(oList, customerID, menuID, numOfTables, eventDate);
                print_Fill_Order(oList.searchOrder(customerID, menuID, eventDate));
            }else{
                System.out.println("\n-----------SYSTEM ALERT----------");
                System.out.println("RETURNING TO MENU....!!!");
                System.out.println("---------------------------------\n");
                return;
            }
        }while(menuView.askingChoice("Do you want to continously place another ORDER?"));
    }
    //END-FUNCTION_5
    
    //FUNCTION_6
    private void save_Order_Update(String orderID, String customerID, String menuID, Date eventDate, int numOfTables){
        int pos = oList.findTheId(orderID);
        try {
            oList.updateInformation(pos, new Order(orderID, eventDate, customerID, menuID, numOfTables));
            System.out.println("......");
            System.out.println("Successfully save new info");
        } catch (Exception e) {
            System.out.println("......");
            System.out.println("Something bad happen!!!");
            
        }
    }
    public void update_information_Order(){
        System.out.println("----UPDATE ORDER----");
        
        String orderID="";
        String customerID="";
        String menuID=""; //Update
        Date eventDate= null; //Update
        Date currentTime = new Date();
        int numOfTables; //Update
        
        if(oList.isListEmpty()){
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Order-List is empty !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        
        do{
            do {
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("Id must exist in Order List!!!");
                System.out.println("---------------------------------\n");
                orderID = Inputter.inputString("Enter ID of ORDER here: ", "ID is not acceptable!!!");
                if (oList.isIdExist(orderID)) {
                    customerID = oList.searchById(orderID).getCustomerId();
                    System.out.println("");
                    break;
                } else {
                    System.out.println("\n-----------SYSTEM ALERT----------");
                    System.out.println("This ID doesn't exist!!!");
                    System.out.println("---------------------------------\n");
                    if (menuView.askingChoice("Do you want to try again?")) {
                        System.out.println("let's begin again!!!\n");
                    } else {
                        System.out.println("\n-----------SYSTEM ALERT----------");
                        System.out.println("RETURNING TO MENU....!!!");
                        System.out.println("---------------------------------\n");
                        return;
                    }
                }
            } while (true);
            
            if(menuView.askingChoice("Do you want to change \"Feast Menu Id\" ?")){
                fmList.displayFmList();
                do {
                    System.out.println("\n--------------NOTICE-------------");
                    System.out.println("Id must exist on list!!!");
                    System.out.println("---------------------------------\n");
                    menuID = Inputter.inputString("Enter ID of Feast Menu here: ", "ID is not acceptable!!!"
                    );
                    if (fmList.isIdExist(menuID)) {
                        System.out.println("");
                        break;
                    } else {
                        System.out.println("\n-----------SYSTEM ALERT----------");
                        System.out.println("This ID doesn't exist!!!");
                        System.out.println("---------------------------------\n");
                        if (menuView.askingChoice("Do you want to try again?")) {
                            System.out.println("let's begin again!!!\n");
                        } else {
                            System.out.println("\n-----------SYSTEM ALERT----------");
                            System.out.println("RETURNING TO MENU....!!!");
                            System.out.println("---------------------------------\n");
                            return;
                        }
                    }
                } while (true);
            }else{
                menuID = oList.searchById(orderID).getMenuId();
            }
            
            if(menuView.askingChoice("Do you want to change \"Number Of Tables\" ?")){
                System.out.println("\n--------------NOTICE-------------");
                System.out.println("This number of table must be LARGER THAN 0 !!!");
                System.out.println("---------------------------------\n");
                numOfTables=Inputter.inputNumberLargerThan("Enter tables here: ", "This number is not acceptable", 0);
            }else{
                numOfTables = oList.searchById(orderID).getNumOfTables();
            }
            
            if(menuView.askingChoice("Do you want to change \"Date Of Event\"")){
                do{
                    System.out.println("\n--------------NOTICE-------------");
                    System.out.println("Date must exist !!!");
                    System.out.println("Enter date follow this FORMAT");
                    System.out.println("(hour : minutes) Date/Month/Year");
                    System.out.println("---------------------------------\n");
                    eventDate = Inputter.inputDate("Enter date here: ", "Date is not in valid or wrong format!!!");
                    if(eventDate.compareTo(currentTime)<0){
                        System.out.println("Date must be larger than current time right now");
                    }else{
                        break;
                    }
                }while(true);
            }else{
                eventDate = oList.searchById(orderID).getEventDate();
            }
            
            save_Order_Update(orderID, customerID, menuID, eventDate, numOfTables);
            System.out.println("\n---------------------------------");
            System.out.println("Order is updated here: ");
            System.out.println(oList.searchById(orderID));
            System.out.println("---------------------------------\n");
        }while(menuView.askingChoice("Do you want to update another OrderID ?"));
    }
    //END-FUNCTION_6
    
    //FUNCTION_7
    public void save_to_File(){
        System.out.println("\n-----------SYSTEM ALERT----------");
        System.out.println("Saving....!!!");
        System.out.println("---------------------------------\n");
        cuList.writeToFile();
        oList.writeToFile();
        System.out.println("Saving successfully!!!");
        System.out.println("\n-----------SYSTEM ALERT----------");
        System.out.println("RETURNING TO MENU....!!!");
        System.out.println("---------------------------------\n");
    }
    //END FUNCTion_7
    //FUNCTION_8
    public void displayCustomerList(){
        if(cuList.isListEmpty()){
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Customer-List is empty !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        cuList.display_Customer_Table_List(()->cuList.displayList());
    }
    
    public void displayOrderList(){
        if(oList.isListEmpty()){
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Order-List is empty !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        if(fmList.isListEmpty()){
            System.out.println("\n-----------SYSTEM ALERT----------");
            System.out.println("Feast-Menu-List is empty !!!");
            System.out.println("---------------------------------\n");
            return;
        }
        oList.table_Order_List(fmList);
    }
    
    //END FUNCTION_8
    
    //Function_9
    public void findThePhoneNumber(){
        String phone="";
        System.out.println("---------------------------------");
        System.out.println("Phone MUST HAVE exactly 10 digit and acceptable VietNam's hotline");
        System.out.println("---------------------------------");
        phone = Inputter.inputString("Enter phone of Customer here: ",
                "Phone is not acceptable!!!",
                checkValidInput.regex_Phone
        );
        System.out.println("");
        if(cuList.searchByPhone(phone)!= null){
            System.out.println(cuList.searchByPhone(phone).toString());
        }else{
            System.out.println("Not found!!!!");
        }
    }
}

