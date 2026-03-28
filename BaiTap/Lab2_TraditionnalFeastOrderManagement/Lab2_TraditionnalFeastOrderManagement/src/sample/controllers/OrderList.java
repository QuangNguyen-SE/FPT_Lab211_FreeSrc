/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.controllers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import sample.model.Customer;
import sample.model.FeastMenu;
import sample.model.I_List;
import sample.model.FeastOrder;
import sample.utils.Utils;

public class OrderList extends ArrayList<FeastOrder> implements I_List{
    private ArrayList<Customer> listCustomer = new ArrayList();
    private ArrayList<FeastMenu> listFeastMenu = new ArrayList();

    @Override
    public void registerACustomer() {
        String code, confirm;
        Customer customerDuplicated;
        do {
            do {
                code = Utils.regexString("Enter Code(Ex C1234,G1234,K1234): ", "The first characters is C,G,K and 4 digits", Utils.ID_VALID);
                customerDuplicated = getCustomerByCode(code);
                if (customerDuplicated != null) {
                    System.out.println("Duiplicated Code.Input again!");
                }
            } while (customerDuplicated != null);
            String name = Utils.regexString("Enter Name: ", "Length must be between 2 and 25 characters.", Utils.NAME_VALID);
            String phone = Utils.regexString("Enter Phone(Ex 0xx..): ", "Must exactly 10 digits", Utils.PHONE_VALID);
            String email = Utils.regexString("Enter Email: ", "Wrong format email.Input again!", Utils.EMAIL_VALID);
            listCustomer.add(new Customer(code, name, phone, email));
            System.out.println("Customer's information has been added.Success");
            confirm = Utils.regexString("Do you want to add continues(y/n): ", "Just y or n", "^[Y|y|N|n]$");
        } while (confirm.equalsIgnoreCase("y"));
    }

    public Customer getCustomerByCode(String code) {
        Customer c = null;
        for (Customer customer : listCustomer) {
            if (customer.getCode().equalsIgnoreCase(code)) {
                c = customer;
            }
        }
        return c;
    }
    @Override
    public void updateACustomer() {
        String code = Utils.regexString("Enter Code(Ex C1234,G1234,K1234): ", "The first characters is C,G,K and 4 digits", Utils.ID_VALID);
        Customer c = getCustomerByCode(code);
        if (c == null) {
            System.out.println("This customer does not exist.");
        } else {
            String newName = Utils.updateRegexString("Enter New Name: ", c.getName(), Utils.NAME_VALID);
            c.setName(newName);
            String newPhone = Utils.updateRegexString("Enter New Phone: ", c.getPhone(), Utils.PHONE_VALID);
            c.setPhone(newPhone);
            String newEmail = Utils.updateRegexString("Enter New Email: ", c.getEmail(), Utils.EMAIL_VALID);
            c.setEmail(newEmail);
            System.out.println("Customer's information has been updated.Success.");
        }
    }
    @Override
    public void searchCustomters() {
        ArrayList<Customer> listResult = new ArrayList();
        String name = Utils.getString("Enter Name Search: ", "Not blank.Input again!");
        for (Customer customer : listCustomer) {
            if (customer.getName().toLowerCase().contains(name.toLowerCase())) {
                listResult.add(customer);
            }
        }
        if (listResult.isEmpty()) {
            System.out.println("No one matches the search criteria!");
        } else {
            Collections.sort(listResult, (o1, o2) -> {
                return o1.getName().compareToIgnoreCase(o2.getName());
            });
            System.out.println("Matching Customers: " + name);
            System.out.println("-----------------------------------------------------------------");
            System.out.println("Code    | Customer Name      | Phone      |Email                 ");
            System.out.println("-----------------------------------------------------------------");
            for (Customer customer : listResult) {
                if (customer.getName().toLowerCase().contains(name.toLowerCase())) {
                    System.out.printf("%-8s|%-20s|%-12s|%-20s|\n", customer.getCode(), customer.getName(), customer.getPhone(), customer.getEmail());
                }
            }
            System.out.println("-----------------------------------------------------------------");
        }
    }
    @Override
    public void displayFeastMenu() {
        File filePath = new File("FeastMenu.csv");
        if (filePath.exists()) {
            try {
                FileReader fr = new FileReader(filePath);
                BufferedReader br = new BufferedReader(fr);
                String line = "";
                line = br.readLine();
                while (true) {
                    line = br.readLine();
                    if (line == null) {
                        break;
                    }
                    String menuFeast[] = line.split(",");
                    String code = menuFeast[0].trim();
                    String name = menuFeast[1].trim();
                    int price = Integer.parseInt(menuFeast[2].trim());
                    String description = menuFeast[3].trim();
                    listFeastMenu.add(new FeastMenu(code, name, price, description));

                }
            } catch (Exception e) {
                System.out.println("Cannot read data from FeastMenu.csv. Please check it.");
            }
        }
        if (!listFeastMenu.isEmpty()) {
            Collections.sort(listFeastMenu, (o1, o2) -> {
                return o1.getPrice() - o2.getPrice();
            });
            System.out.println("-----------------------------------------------");
            System.out.println("List of Set Menus for ordering party: ");
            System.out.println("-----------------------------------------------");
            for (FeastMenu fm : listFeastMenu) {
                System.out.println("Code      : " + fm.getCode());
                System.out.println("Name      : " + fm.getName());
                System.out.println("Price     : " + fm.getPrice() + " VND");
                System.out.println("Ingredients: ");
                String description[] = fm.getDescription().split("#");
                for (String s : description) {
                    System.out.println(s);
                }
                System.out.println("-----------------------------------------------");
            }
        }
    }
    @Override
    public void placeAFeastOrder() {
        int orderID;
        if (this.isEmpty()) {
            orderID = 1;
        } else {
            int maxOrderID = 0;
            for (FeastOrder o : this) {
                if (maxOrderID < o.getOrderID()) {
                    maxOrderID = o.getOrderID();
                }
            }
            orderID = maxOrderID + 1;
        }
        String customerID = Utils.regexString("Enter Code(Ex C1234,G1234,K1234): ", "The first characters is C,G,K and 4 digits", Utils.ID_VALID);
        Customer c = getCustomerByCode(customerID);
        if (c == null) {
            System.out.println("Not found customer.Order Fail!");
        } else {
            displayFeastMenu();
            String setMenuID = Utils.getString("Enter ID Feast Menu: ", "Not blank.Input again!");
            FeastMenu choiceFeastMenu = null;
            for (FeastMenu fm : listFeastMenu) {
                if (fm.getCode().equalsIgnoreCase(setMenuID)) {
                    choiceFeastMenu = fm;
                }
            }
            if (choiceFeastMenu == null) {
                System.out.println("Not found feast menu.Order Fail!");
            } else {
                Date eventDate, now;
                do {
                    eventDate = Utils.getDate("Enter Event Date(dd/MM/yyyy HH:mm): ", "Wrong format.Input again!");
                    now = new Date();
                    if (eventDate.compareTo(now) < 0) {
                        System.out.println("Event Date must be greater than date current");
                    }
                } while (eventDate.compareTo(now) < 0);

                boolean checkDuplicate = false;
                for (FeastOrder ord : this) {
                    if (ord.getCustomerID().equalsIgnoreCase(customerID) && ord.getSetMenuID().equalsIgnoreCase(setMenuID)
                            && ord.getEventDate().compareTo(eventDate) == 0) {
                        checkDuplicate = true;
                    }
                }

                if (checkDuplicate) {
                    System.out.println("Order is exist!Dupplicate data!");
                } else {
                    int numberOfTable = Utils.getAnInteger("Enter Number of Tables: ", "More than 0.Input again!", 0);
                    int totalOfPrice = numberOfTable * choiceFeastMenu.getPrice();
                    FeastOrder newOrder = new FeastOrder(orderID, eventDate, customerID, setMenuID, numberOfTable, totalOfPrice);
                    this.add(newOrder);
                    System.out.println("Order successful!");
                    System.out.println("-----------------------------------------------");
                    System.out.println("Customer order information [Order ID: " + orderID + "]");
                    System.out.println("-----------------------------------------------");
                    System.out.println("Code           : " + c.getCode());
                    System.out.println("Customer name  : " + c.getName());
                    System.out.println("Phone number   : " + c.getPhone());
                    System.out.println("Email          : " + c.getEmail());
                    System.out.println("-----------------------------------------------");
                    System.out.println("Code of Set Menu: " + choiceFeastMenu.getCode());
                    System.out.println("Set menu name   : " + choiceFeastMenu.getName());
                    System.out.println("Event date      : " + Utils.sdf.format(newOrder.getEventDate()));
                    System.out.println("Number of talbes: " + newOrder.getNumberOfTable());
                    System.out.println("Price           : " + choiceFeastMenu.getPrice());
                    System.out.println("Ingredients: ");
                    String description[] = choiceFeastMenu.getDescription().split("#");
                    for (String s : description) {
                        System.out.println(s);
                    }
                    System.out.println("-----------------------------------------------");
                    System.out.println("Total cost      : " + newOrder.getTotalOfPrice());
                    System.out.println("-----------------------------------------------");
                }
            }
        }
    }
    @Override
    public void updateAnOrder() {
        FeastOrder orderUpdate = null;
        int orderID = Utils.getAnInteger("Enter Order ID Update: ", "More than 0.", 1);
        for (FeastOrder ord : this) {
            if (ord.getOrderID() == orderID) {
                orderUpdate = ord;
            }
        }
        if (orderUpdate == null) {
            System.out.println("This Order does not exist.");
        } else {
            int priceOfFeastMenu = 0;
            String newMenuID = Utils.updateString("Enter ID Feast Menu: ", orderUpdate.getSetMenuID());
            if (!newMenuID.equalsIgnoreCase(orderUpdate.getSetMenuID())) {
                displayFeastMenu();
                FeastMenu newFeastMenu = null;
                for (FeastMenu fm : listFeastMenu) {
                    if (fm.getCode().equalsIgnoreCase(newMenuID)) {
                        newFeastMenu = fm;
                        priceOfFeastMenu = fm.getPrice();
                    }
                }
                if (newFeastMenu == null) {
                    System.out.println("Feast Menu ID does not exist!Can't update!");
                } else {
                    orderUpdate.setSetMenuID(newMenuID);
                    System.out.println("Update Feast Menu ID Succes!");
                }
            }
            int newNumberOfTables = Utils.updateAnInteger("Enter New Number Of Tables: ", 1, orderUpdate.getNumberOfTable());
            orderUpdate.setNumberOfTable(newNumberOfTables);
            Date newEventDate = Utils.updateDate("Enter New Date(dd/MM/yyyy HH:mm): ", orderUpdate.getEventDate());
            orderUpdate.setEventDate(newEventDate);

            int newTotalOfPrice = priceOfFeastMenu * newNumberOfTables;
            orderUpdate.setTotalOfPrice(newTotalOfPrice);
            System.out.println("Update Order Success!");
        }
    }
    @Override
    public void displayDataLists() {
        int choice = Utils.getAnInteger("Enter Choice Display All List[1.Customer 2.Order]: ", "Just 1 or 2", 1, 2);
        switch (choice) {
            case 1:
                if (listCustomer.isEmpty()) {
                    System.out.println("List Cumtomer Empty.Nothing to print");
                } else {
                    Collections.sort(listCustomer, (o1, o2) -> {
                        return o1.getName().compareToIgnoreCase(o2.getName());
                    });
                    System.out.println("-------------------------------------------------------------------------");
                    System.out.println("Code      | Customer Name           | Phone      | Email     ");
                    System.out.println("-------------------------------------------------------------------------");
                    for (Customer ctm : listCustomer) {
                        System.out.printf("%-10s|%-25s|%-12s|%-20s\n", ctm.getCode(), ctm.getName(), ctm.getPhone(), ctm.getEmail());
                    }
                    System.out.println("-------------------------------------------------------------------------");
                }
                break;
            case 2:
                if (this.isEmpty()) {
                    System.out.println("List Order Empty.Nothing to print.");
                } else {
                    Collections.sort(this, (o1, o2) -> {
                        return o1.getEventDate().compareTo(o2.getEventDate());
                    });
                    System.out.println("-----------------------------------------------------------------------------------");
                    System.out.println("ID    |     Event Date     |Customer ID| Set Menu | Price    | Tables |        Cost");
                    System.out.println("-----------------------------------------------------------------------------------");
                    for (FeastOrder ord : this) {
                        System.out.printf("%-6s|%-20s|%-11s|%-10s|%10d|%8d|%12d|\n", ord.getOrderID(), Utils.sdf.format(ord.getEventDate()), ord.getCustomerID(),
                                ord.getSetMenuID(), ord.getTotalOfPrice(), ord.getNumberOfTable(), ord.getTotalOfPrice());
                    }
                    System.out.println("-----------------------------------------------------------------------------------");
                }
                break;
        }
    }
    @Override
    public void loadDataFromFile() {
        try {
            FileInputStream fis = new FileInputStream("customers.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            listCustomer = (ArrayList<Customer>) ois.readObject();
            ois.close();
            fis.close();
        } catch (Exception e) {
            System.out.println("Load data from customers.dat fail!");
        }
        ArrayList<FeastOrder> listOrderFile = new ArrayList();
        try {
            FileInputStream fis = new FileInputStream("feast_order_service.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            listOrderFile = (ArrayList<FeastOrder>) ois.readObject();
            ois.close();
            fis.close();
        } catch (Exception e) {
            System.out.println("Load data from feast_order_service.dat fail!");
        }
        if(!listOrderFile.isEmpty()){
            for (FeastOrder or : listOrderFile) {
                this.add(or);
            }
        }
    }
    @Override
    public void saveDataToFile() {
        boolean checkCustomer = true;
        try {
            FileOutputStream fos = new FileOutputStream("customers.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(listCustomer);
            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println("Save data to customers.dat fail!");
            checkCustomer = false;
        }
        if (checkCustomer) {
            System.out.println("Save data to customers.dat successfully!");
        }

        ArrayList<FeastOrder> list = new ArrayList<>();
        for (FeastOrder fo : this) {
            list.add(fo);
        }
        boolean checkOrder = true;
        try {
            FileOutputStream fos = new FileOutputStream("feast_order_service.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(list);
            oos.close();
            fos.close();
        } catch (Exception e) {
            System.out.println("Save data to feast_order_service.dat fail!");
            checkOrder = false;
        }
        if (checkOrder) {
            System.out.println("Save data to feast_order_service.dat successfully!");
        }
    }
}
