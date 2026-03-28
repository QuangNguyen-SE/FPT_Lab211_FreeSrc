/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sample.view;

import java.util.ArrayList;
import java.util.HashMap;
import sample.model.Room;

/**
 *
 * @author Admin
 */
public class Test {
    public static void main(String[] args) {
        Room r1 = new Room("R1", "A1", "A", 1, 1, "A");
        Room r2 = new Room("R2", "A", "A", 1, 1, "A");
        Room r3 = new Room("R3", "A", "A", 1, 1, "A");
        Room r4 = new Room("R1", "A4", "A", 1, 1, "A");
        
        ArrayList<Room> list = new ArrayList();
        list.add(r1);
        list.add(r2);
        list.add(r3);
        list.add(r4);
        for (Room r : list) {
            System.out.println(r.toString());
        }
                
        System.out.println("Cach ra");
        HashMap<String ,Room> map = new HashMap(); // trùng
        map.put(r1.getId(), r1);
        map.put(r2.getId(), r2);
        map.put(r3.getId(), r3);
        map.put(r4.getId(), r4);
        
        for (Room r : map.values()) {
            System.out.println(r.toString());
        }
    }
}
