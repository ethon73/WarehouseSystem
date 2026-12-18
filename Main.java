import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {

    public static HashMap<String, BoxType> boxDict;
    public static HashMap<Character, BoxType> charBoxDict;
    public static ArrayList<Warehouse> warehouses;
    public static void main(String[] args) {
        System.out.println("Starting");


        ReceivingSystem receiver = new ReceivingSystem();
        Scanner kb = new Scanner (System.in);
        receiver.runMenu(kb);
        kb.close();
        warehouses = receiver.getWarehouses();
        boxDict = receiver.getTypes();

        PlacementSystem placer = new PlacementSystem(warehouses);
        placer.placeBoxes();

        //Display takes Char, BoxType Mapping so need to convert each string to char
        charBoxDict = new HashMap<>();
        for (String curKey : boxDict.keySet()) {
            charBoxDict.put(curKey.charAt(0), boxDict.get(curKey));
        }
        DisplaySystem display = new DisplaySystem(placer);
        display.setWarehouse(warehouses);
        display.setBoxTypes(charBoxDict);
        SwingUtilities.invokeLater(display::start);
    }
}
