/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Controll;

/**
 *
 * @author LENOVO
 */
public interface FileIO {
    void readTxtFile();
    void writeTxtFile();
}
//for (String roomType : reportList.keySet()) {
//            for (Guest guest : gList.gList) {
//                Room room = rList.searchRoomID(guest.getRoom_ID());
//                if(room.getRoomType().equalsIgnoreCase(roomType)){
//                    amount+=room.getDailyRate();
//                }
//            }
//            System.out.printf("  %-11s|%-12s\n", roomType,
//                    DataFormatter.formatPrice(amount*reportList.get(roomType))
//                    );
//       
//        }

//int countRoom=0;
//            HashMap<String, Integer> mapRoomId = new HashMap<>();
//            for (Guest guest : listReport.gList) {
//                mapRoomId.put(guest.getRoom_ID(), countTotalDayUsingRoom(guest.getRoom_ID()));
//            }
//            System.out.println("");
//            System.out.println("Monthly Revenue Report: "+check_in);
//            System.out.println("-------+--------------------+----------+-------+----------");
//            System.out.println("RoomID | RoomName           | Type     | Rate  | Amount   ");
//            System.out.println("-------+--------------------+----------+-------+----------");
//            for (String roomID : mapRoomId.keySet()) {
//                for (Guest guest : listReport.gList) {
//                    if(roomID.equalsIgnoreCase(guest.getRoom_ID()))
//                        countRoom++;
//                }
//                Room room = rList.searchRoomID(roomID);
//                System.out.printf("%-7s| %-19s| %-9s|%-6s| %-10s\n", room.getRoomID(), 
//                        room.getRoomName(), room.getRoomType(), DataFormatter.formatPrice(room.getDailyRate()), 
//                        DataFormatter.formatPrice(room.getDailyRate() * countRoom * mapRoomId.get(room.getRoomID()))
//                );
//            }
//            System.out.println("-------+--------------------+----------+-------+----------");
//            System.out.println("");
//        }