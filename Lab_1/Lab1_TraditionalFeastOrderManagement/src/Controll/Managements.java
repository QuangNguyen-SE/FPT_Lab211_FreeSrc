/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controll;

/**
 *
 * @author LENOVO
 */
public interface Managements <T>{ 
    
    void displayList();
    boolean isListEmpty();
    int listSize();
    void addNew(T value);
    T searchById(String id);
    void updateInformation(int pos, T value);
    void deleteById(String id);
    void deleteAll();
}
