/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controll;

/**
 *
 * @author LENOVO
 */
public interface ListControll <T> {
    public boolean isListEmpty();
    public void addNew(T obj);
    public T searchById(String id);
    public void updateById(int pos, T obj);
    public void removeById(String id);
    public void deleteAll();
    public void displayAll();
}
