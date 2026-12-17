// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.Scanner;
// import javax.swing.SwingUtilities;

// public class testcases {

//     public static HashMap<String, BoxType> boxDict;
//     public static HashMap<Character, BoxType> charBoxDict;
//     public static ArrayList<Warehouse> warehouses;
//     public static void main(String[] args) {
//         System.out.println("Starting");
//         // boxDict = new HashMap<>();
//         // boxDict.put("A", new BoxType(10, 10, 10));
//         // boxDict.put("B", new BoxType(10, 8, 6));
//         // boxDict.put("C", new BoxType(10, 5, 5));
//         // boxDict.put("D", new BoxType(6, 6, 6));
//         // boxDict.put("E", new BoxType(4, 4, 4));

//         // warehouses = new ArrayList<>();

//         // //complex test case 2
//         // // --- Warehouse 101 ---
//         // Warehouse w101 = new Warehouse(1000, 1000, 101);
//         // Truck w1t1 = new Truck("W1-T1", 14, 14, 9, 160);
//         // Truck w1t2 = new Truck("W1-T2", 10, 16, 7, 110);
//         // Truck w1t3 = new Truck("W1-T3", 8, 12, 10, 85);
//         // w101.addTruck(w1t1);
//         // w101.addTruck(w1t2);
//         // w101.addTruck(w1t3);

//         // Box b101 = new Box("Core Switch Rack", 'B', 52);      // forced on W1-T1 (10x8x6, 52g)
//         // Box b102 = new Box("UPS Battery Pack", 'D', 38);      // forced on W1-T1 (6x6x6, 38g)
//         // Box b103 = new Box("High-Bay Server", 'A', 75);       // 10x10x10 -> height 10 fails W1-T1(9) & W1-T2(7); width 10 fails W1-T3(8)
//         // Box b104 = new Box("Monitor Array", 'B', 48);         // 10x8x6 -> height 6 fits W1-T1(9) & W1-T2(7)
//         // Box b105 = new Box("Rack Shelf Kit", 'C', 32);        // 10x5x5 -> height 5 fits W1-T1 & W1-T2
//         // Box b106 = new Box("Diagnostic Module", 'D', 26);     // 6x6x6 -> fits any width >= 6, height >= 6
//         // Box b107 = new Box("Fiber Spool", 'E', 19);           // 4x4x4 -> small high-density/low-area filler
//         // Box b108 = new Box("Docking Station", 'C', 28);       // 10x5x5

//         // w101.addBox(b101);
//         // w101.addBox(b102);
//         // w101.addBox(b103);
//         // w101.addBox(b104);
//         // w101.addBox(b105);
//         // w101.addBox(b106);
//         // w101.addBox(b107);
//         // w101.addBox(b108);

//         // // --- Warehouse 202 ---
//         // Warehouse w202 = new Warehouse(1000, 1000, 202);
//         // Truck w2t1 = new Truck("W2-T1", 12, 12, 8, 120);
//         // Truck w2t2 = new Truck("W2-T2", 10, 10, 10, 95);
//         // w202.addTruck(w2t1);
//         // w202.addTruck(w2t2);

//         // Box b201 = new Box("Medical Imaging Cart", 'B', 60);  // forced on W2-T1 (10x8x6, 60g)
//         // Box b202 = new Box("Damaged Hazmat Crate", 'E', 15);  // unshippable
//         // b202.setShippable(false);
//         // Box b203 = new Box("Blade Enclosure", 'A', 55);       // 10x10x10 -> height 10 fails W2-T1(8), fits W2-T2(10)
//         // Box b204 = new Box("Control Console", 'C', 34);       // 10x5x5
//         // Box b205 = new Box("Calibration Unit", 'D', 29);      // 6x6x6
//         // Box b206 = new Box("Sensor Node", 'E', 14);           // 4x4x4

//         // w202.addBox(b201);
//         // w202.addBox(b202);
//         // w202.addBox(b203);
//         // w202.addBox(b204);
//         // w202.addBox(b205);
//         // w202.addBox(b206);

//         // // --- Warehouse 303 ---
//         // Warehouse w303 = new Warehouse(1000, 1000, 303);
//         // Truck w3t1 = new Truck("W3-T1", 10, 10, 6, 75);
//         // Truck w3t2 = new Truck("W3-T2", 8, 8, 8, 50);
//         // w303.addTruck(w3t1);
//         // w303.addTruck(w3t2);

//         // Box b301 = new Box("Tall Cabinet", 'A', 40);          // forced on W3-T1, but height 10 > W3-T1 height 6
//         // Box b302 = new Box("Compact Router", 'D', 24);        // 6x6x6
//         // Box b303 = new Box("Patch Array", 'C', 27);           // 10x5x5 -> width 10 fails W3-T2(8), height 5 fails W3-T1(6)? No, 5 <= 6, fits W3-T1
//         // Box b304 = new Box("Adapter Pack", 'E', 16);          // 4x4x4
//         // Box b305 = new Box("Telemetry Box", 'D', 22);         // 6x6x6

//         // w303.addBox(b301);
//         // w303.addBox(b302);
//         // w303.addBox(b303);
//         // w303.addBox(b304);
//         // w303.addBox(b305);

//         // warehouses.add(w101);
//         // warehouses.add(w202);
//         // warehouses.add(w303);


//         ReceivingSystem receiver = new ReceivingSystem();
//         Scanner kb = new Scanner (System.in);
//         receiver.runMenu(kb);
//         kb.close();
//         warehouses = receiver.getWarehouses();
//         boxDict = receiver.getTypes();
//         PlacementSystem placer = new PlacementSystem(warehouses);
//         // system.forceBox(w1t1, b101);
//         // system.forceBox(w1t1, b102);
//         // system.forceBox(w2t1, b201);
//         // system.forceBox(w3t1, b301);
//         placer.placeBoxes();
//         DisplaySystem display = new DisplaySystem();
//         display.setWarehouse(warehouses);

//         //Display takes Char, BoxType Mapping so need to convert each string to char
//         charBoxDict = new HashMap<>();
//         for (String curKey : boxDict.keySet()) {
//             charBoxDict.put(curKey.charAt(0), boxDict.get(curKey));
//         }
//         display.setBoxTypes(charBoxDict);
//         SwingUtilities.invokeLater(display::start);



//         for (Warehouse w : warehouses) {
//             System.out.println("=== Warehouse: " + w.getId() + " ===");
//             for (Truck t : w.trucks) {
//                 System.out.println(t.getId() + " weight: " + t.getWeight() + "/" + t.getMaxWeight());
//                 for (Box placed : t.getBoxes()) {
//                     System.out.println("  - " + placed + " at (" + placed.getXPos() + ", " + placed.getYPos() + ")");
//                 }
//             }
//             System.out.println("Remaining unplaced in " + w.getId() + ": " + w.boxes.size());
//             for (Box rem : w.boxes) {
//                 System.out.println("  * " + rem);
//             }
//         }

//         //complex test case 1
//         // Warehouse hq = new Warehouse(1000, 1000, 1);
//         // Truck t1 = new Truck("HQ-101", 12, 16, 8, 140);
//         // Truck t2 = new Truck("HQ-102", 10, 12, 7, 100);
//         // Truck t3 = new Truck("HQ-103", 8, 10, 9, 70);
//         // hq.addTruck(t1);
//         // hq.addTruck(t2);
//         // hq.addTruck(t3);

//         // Box b1 = new Box("Workstation Pallet", 'D', 35);   // forced onto t1 (6x6x6)
//         // Box b2 = new Box("Audio Interface", 'E', 18);      // forced onto t1 (4x4x4)
//         // Box b3 = new Box("Server Rack Unit", 'A', 65);     // 10x10x10 -> height 10 fails t1(8) and t2(7), fits t3(9) if weight allows
//         // Box b4 = new Box("Display Bundle", 'B', 55);       // 10x8x6
//         // Box b5 = new Box("Tablet Case", 'C', 30);          // 10x5x5
//         // Box b6 = new Box("Sensor Kit", 'D', 28);           // 6x6x6
//         // Box b7 = new Box("Cable Crate", 'E', 20);          // 4x4x4
//         // Box b8 = new Box("POS Terminal Pack", 'C', 24);     // 10x5x5
//         // Box b9 = new Box("Kiosk Frame", 'B', 45);          // 10x8x6

//         // hq.addBox(b1);
//         // hq.addBox(b2);
//         // hq.addBox(b3);
//         // hq.addBox(b4);
//         // hq.addBox(b5);
//         // hq.addBox(b6);
//         // hq.addBox(b7);
//         // hq.addBox(b8);
//         // hq.addBox(b9);

//         // Warehouse north = new Warehouse(1000, 1000, 2);
//         // Truck t4 = new Truck("NR-201", 14, 14, 10, 220);
//         // north.addTruck(t4);

//         // Box b10 = new Box("Medical Cart", 'B', 70);       // forced onto t4 (10x8x6)
//         // Box b11 = new Box("Oversized Tower", 'A', 40);    // 10x10x10 -> fits t4 height 10
//         // Box b12 = new Box("Skyscraper Crate", 'A', 50);   // forced onto t4, but let's make an impossible box via custom/tall type or check behavior
//         // Box b13 = new Box("Lab Module", 'D', 42);         // 6x6x6
//         // Box b14 = new Box("Spare Parts Box", 'E', 12);    // 4x4x4

//         // north.addBox(b10);
//         // north.addBox(b11);
//         // north.addBox(b12);
//         // north.addBox(b13);
//         // north.addBox(b14);

//         // warehouses.add(hq);
//         // warehouses.add(north);

//         // PlacementSystem system = new PlacementSystem(warehouses);
//         // system.forceBox(t1, b1);
//         // system.forceBox(t1, b2);
//         // system.forceBox(t4, b10);
//         // system.placeBoxes();

//         // for (Warehouse w : warehouses) {
//         //     System.out.println("=== Warehouse: " + w.getId() + " ===");
//         //     for (Truck t : w.trucks) {
//         //         System.out.println(t.getId() + " weight: " + t.getWeight() + "/" + t.getMaxWeight());
//         //         for (Box placed : t.getBoxes()) {
//         //             System.out.println("  - " + placed + " at (" + placed.getX() + ", " + placed.getY() + ")");
//         //         }
//         //     }
//         //     System.out.println("Remaining unplaced in " + w.getId() + ": " + w.boxes.size());
//         //     for (Box rem : w.boxes) {
//         //         System.out.println("  * " + rem);
//         //     }
//         // }

//         //simple test case
//         // Warehouse hq = new Warehouse(1, 1000, 1000);
//         // warehouses.add(hq);

//         // Truck t1 = new Truck("AAA 111", 10, 20, 8, 100);
//         // hq.addTruck(t1);
//         // Box b1 = new Box("Lenovo P14s", 'D', 20);
//         // Box b2 = new Box("Arcane Vinyl", 'E', 15);
//         // Box b3 = new Box("S23U", 'A', 30);
//         // Box b4 = new Box("Ring", 'B', 50);
//         // hq.addBox(b1);
//         // hq.addBox(b2);
//         // hq.addBox(b3);
//         // hq.addBox(b4);

//         // PlacementSystem system = new PlacementSystem(warehouses);
//         // system.forceBox(t1, b1);
//         // system.forceBox(t1, b2);
//         // system.forceBox(t1, b3);
//         // system.forceBox(t1, b4);
//         // system.placeBoxes();

//         // System.out.println("t1 weight: " + t1.getWeight() + "/" + t1.getMaxWeight());
//         // System.out.println("Boxes placed in t1:");
//         // for (Box placed : t1.getBoxes()) {
//         //     System.out.println("  - " + placed + " at (" + placed.getX() + ", " + placed.getY() + ")");
//         // }
//         // System.out.println("Remaining in hq: " + hq.boxes.size());

//     }
    
// }
