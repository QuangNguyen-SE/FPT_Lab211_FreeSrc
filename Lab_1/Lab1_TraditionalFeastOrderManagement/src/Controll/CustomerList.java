/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controll;

import Model.Customers;
import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.function.Consumer;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author LENOVO
 */
public class CustomerList implements Managements<Customers>, FileFile {

    ArrayList<Customers> cuList;

    public CustomerList() {
        cuList = new ArrayList();
    }

    public CustomerList(ArrayList<Customers> cuList) {
        this.cuList = cuList;
    }

    public void display_Customer_Table_List(Runnable func) {
        System.out.println("\n------------------------------------------------------------------------------");
        String format = "%-10s|%-25s|%-20s|%-30s";
        String code = "Code";
        String name = "Customer Name";
        String phone = "Phone";
        String email = "email";
        System.out.println(String.format(format, code, name, phone, email));
        System.out.println("------------------------------------------------------------------------------");
        func.run();
        System.out.println("-----------------------------------------------------------------------------\n");
    }

    @Override
    public void displayList() {
        
        for (Customers customers : cuList) {
            System.out.println(customers);
        }
    }

    public void displaySearchName() {
        for (Customers customer : cuList) {
            System.out.println(formatDisplayName(customer));
        }
    }

    public String formatDisplayName(Customers customer) {
        String[] words = customer.getCustomerName().trim().split("\\s+");
        String name = words[words.length - 1];
        String subname = "";
        for (int i = 0; i < words.length - 1; i++) {
            subname = subname.concat(" ").concat(words[i]);
        }

        String format = "%-10s|%-5s,%-20s|%-15s|%-30s";
        return String.format(format,
                customer.getCustomerID(),
                name,
                subname,
                customer.getCustomerPhone(),
                customer.getCustomerEmail()
        );
    }

    @Override
    public boolean isListEmpty() {
        return cuList.isEmpty();
    }

    @Override
    public int listSize() {
        return cuList.size();
    }

    @Override
    public void addNew(Customers customer) {
        cuList.add(customer);
    }

    @Override
    public Customers searchById(String id) {
        for (Customers customer : cuList) {
            if (customer.getCustomerID().equalsIgnoreCase(id)) {
                return customer;
            }
        }
        return null;
    }

    public Customers searchByPhone(String phone) {
        for (Customers customer : cuList) {
            if (customer.getCustomerPhone().equals(phone)) {
                return customer;
            }
        }
        return null;
    }
    
    public void displayCustomerPhone(String phone){
        int count=0;
        for (Customers customer : cuList) {
            if(customer.getCustomerPhone().indexOf(phone)>0){
                count++;
                System.out.println(customer);
            }
        }
        System.out.println("The result match: "+count);
    }
    
    public Customers searchByEmail(String email) {
        for (Customers customer : cuList) {
            if (customer.getCustomerEmail().equals(email)) {
                return customer;
            }
        }
        return null;
    }

    public void sortNameList() {
        Collections.sort(cuList, new Comparator<Customers>() {
            @Override
            public int compare(Customers o1, Customers o2) {
                return o1.getCustomerName().compareToIgnoreCase(o2.getCustomerName());
            }
        });
    }

    public boolean isIdExist(String id) {
        return cuList.contains(searchById(id));
    }

    public int findTheId(String id) {
        return cuList.indexOf(searchById(id));
    }

    @Override
    public void updateInformation(int pos, Customers value) {
        cuList.set(pos, value);
    }

    @Override
    public void deleteById(String id) {
        if (isListEmpty()) {
            readFromFile();
        }
        cuList.remove(searchById(id));
    }

    @Override
    public void deleteAll() {
        if (isListEmpty()) {
            readFromFile();
        }
        cuList.removeAll(cuList);
    }

//    @Override
//    public void readFromFile() {
//        File file = new File("customer.txt");
//        ObjectInputStream ois = null;
//        FileInputStream fis = null;
//        try {
//            fis = new FileInputStream(file);
//            ois = new ObjectInputStream(fis);
//            cuList = (ArrayList<Customers>) ois.readObject();
//            
//        } catch (Exception e) {
//            System.out.println("Something went wrong");
//        }finally{
//            if(ois!=null)
//                try {
//                    ois.close();
//                    fis.close();
//            } catch (IOException ex) {
//                    System.out.println("Can't save in file");
//            }
//        }
//    }
//    @Override
//    public void writeToFile() {
//        File file = new File("customer.txt");
//        ObjectOutputStream oos= null;
//        FileOutputStream fos = null;
//        try {
//            fos = new FileOutputStream(file);
//            oos= new ObjectOutputStream(fos); 
//            oos.writeObject(cuList);
//            oos.flush();
//        } catch (FileNotFoundException ex) {
//            System.out.println("File not found!!!");
//        } catch (IOException ex) {
//            System.out.println("Can't write to file because some issue");
//        }catch (Exception ex){
//            System.out.println("Something bad happen!!!");
//        }finally{
//            if(oos!=null)
//                try {   
//                    oos.close();   
//                    fos.close();
//                } catch (IOException ex) {
//                    System.out.println("Can't save in file");
//            }
//        }
//    }
    @Override
    public void readFromFile() {
        File file = new File("customerTxtData.txt");
        FileReader fr = null;
        BufferedReader br = null;
        if(file.exists()){
            try {
                fr = new FileReader(file);
                br = new BufferedReader(fr);

                while(br.ready()){
                    String line = br.readLine();
                    if (line == null) {
                        break;
                    }else{
                        String[] info = line.trim().split("\\|");
                        if(info.length==4){
                            addNew(new Customers(   info[0].trim(), 
                                                    info[1].trim(), 
                                                    info[2].trim(), 
                                                    info[3].trim())
                            );
                        }else{
                            System.out.println("There's one data not suitable");
                        }
                    }
                }
            } catch (FileNotFoundException ex) {
                System.out.println("File is missing !!!");
                System.out.println("Check the file name: "+ file.getName());
            } catch (Exception ex){
                System.out.println("Something really bad happen!!!");
            }finally{
                try {
                    fr.close();
                    br.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }else{
            System.out.println("File is missing !!!");
            System.out.println("Check the file name: "+ file.getName());
        }
    }
    @Override
    public void writeToFile() {
        File file = new File("customerTxtData.txt");
        PrintWriter pw = null;
        try {
            pw=new PrintWriter(file);
            for (Customers customers : cuList) {
                pw.println(customers);
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not found!!!");
        } catch (Exception ex) {
            System.out.println("Something bad happen!!!");
        } finally {
            pw.close();
        }

    }

}
