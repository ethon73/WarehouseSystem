/*
Placement System for Warehouses
Ethan Oh, Baron Yuan
December 15, 2026
Greedy-based heuristic considered by box density and floor area
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class PlacementSystem {
    private ArrayList<Warehouse> warehouses;
    private HashMap<Box, Truck> forcedBoxes;
    private HashSet<Box> unplaceable;

    public PlacementSystem(ArrayList<Warehouse> warehouses) {
        this.warehouses = warehouses;
        forcedBoxes = new HashMap<>();
        unplaceable = new HashSet<>();
    }

    public void placeBoxes() {
        unplaceable.clear();
        ArrayList<Box> forcedList = new ArrayList<>(forcedBoxes.keySet());
        forcedList.sort((b1, b2) -> Integer.compare(b2.getWidth(true)*b2.getLength(true), b1.getWidth(true)*b1.getLength(true)));
        for (Warehouse warehouse : warehouses) {
            //First check what boxes must be placed in certain trucks
            for (Box b : forcedList) {
                if (warehouse.boxes.contains(b)) {
                    Truck forcedTruck = forcedBoxes.get(b);
                if (forcedTruck.canFit(b)) {
                    placeBox(b, forcedTruck, warehouse);
                }
                else {
                    unplaceable.add(b);
                }
                } 
            }
            //now place other boxes in a greedy algorithm
            ArrayList<Box> toAdd = new ArrayList<>(warehouse.boxes);
            //Sort by biggest floor area taken up first; place biggest boxes first
            toAdd.sort((b1, b2) -> Integer.compare(b2.getWidth(true)*b2.getLength(true), b1.getWidth(true)*b1.getLength(true)));
            for (Box b : toAdd) {
                //dont consider unshippable boxes
                if (!b.getShippable()) {
                    unplaceable.add(b);
                    continue;
                }
                if (unplaceable.contains(b)) {continue;}
                //find best truck based on which truck's available density is closest to the box's
                Truck bestTruck = null;
                double bestDifferential = 1000000;
                for (Truck t : warehouse.trucks) {
                    if (t.canFit(b)) {
                        double curDiff = getBoxDensity(b) - getTargetDensity(t);
                        //note target density includes all free  space including a random 1x1, so true target is lower
                        //thus weight boxes under the density better (skew it to be lower)
                        if (curDiff <= 0) {
                            curDiff = curDiff*(-0.8);
                        }
                        if (curDiff < bestDifferential) {
                            bestDifferential = curDiff;
                            bestTruck = t;
                        }
                    }
                }
                if (bestTruck == null) { //doesnt fit in any truck
                    unplaceable.add(b);
                }
                else {
                    placeBox(b, bestTruck, warehouse);
                }
            }
        }
        printSummary();
    }

    private void placeBox(Box box, Truck truck, Warehouse warehouse) {
        int[] coord = findPlacement(box, truck);
        if (coord == null) {
            unplaceable.add(box);
            return;
        }
        truck.addBox(box);
        warehouse.boxes.remove(box);
        box.setInTruck(truck);
        box.setXPos(coord[0]);
        box.setYPos(coord[1]);
    }

    //place at first valid position found, which is at the back of the truck (work back forward)
    private int[] findPlacement(Box b, Truck t) {
        boolean[][] grid = new boolean[t.getLength(true)][t.getWidth(true)]; //2d grid again
        for (Box p : t.getBoxes()) {
            int startR = p.getYPos(true);
            int startC = p.getXPos(true);
            int pRows = p.getLength(true);
            int pCols = p.getWidth(true);
            for (int r = startR; r < startR + pRows && r < t.getLength(true); r++) {
                for (int c = startC; c < startC + pCols && c < t.getWidth(true); c++) {
                    if (r >= 0 && c >= 0) {
                        grid[r][c] = true;
                    }
                }
            }
        }
        for (int r = 0; r <= t.getLength(true) - b.getLength(true); r++) {
            for (int c = 0; c <= t.getWidth(true) - b.getWidth(true); c++) {
                boolean fitsHere = true;
                for (int travY = 0; travY < b.getLength(true) && fitsHere; travY++) {
                    for (int travX = 0; travX < b.getWidth(true); travX++) {
                        if (grid[r + travY][c + travX]) {
                            fitsHere = false;
                            break;
                        }
                    }
                }
                if (fitsHere) {
                    return new int[] {c, r};
                }
            }
        }
        return null;
    }

    public void forceBox(Truck truck, Box box) {
        forcedBoxes.put(box, truck);
        reset();
        placeBoxes();
        for (Warehouse w : warehouses) {
            w.arrangeBoxes();
        }
    }
    public void moveToWarehouse(Box box, Warehouse warehouse) {
        if (forcedBoxes.containsKey(box)) {
            forcedBoxes.remove(box);
        }
        box.getInTruck().removeBox(box);
        box.setInTruck(null);
        warehouse.addBox(box);
        box.setShippable(false); //temporarily keep in warehouse so visually it doesnt seem like nothing changed; next placement algorithm will allocate to truck
        reset();
        placeBoxes();
        for (Warehouse w : warehouses) {
            w.arrangeBoxes();
        }
        box.setShippable(true);
    }
    public void moveToWarehouse(Box box, int warehouseID) {
        for (Warehouse w : warehouses) {
            if (w.getId() == warehouseID) {
                moveToWarehouse(box, w);
            }
        }
    }

    private double getTargetDensity(Truck t) {
        int remainingSpace = t.getWidth(true)*t.getLength(true);
        for (Box b : t.getBoxes()) {
            remainingSpace -= b.getLength(true)*b.getWidth(true);
        }
        return ((double) t.getMaxWeight() - t.getWeight()) / remainingSpace;
    } //cant return error for dividing by 0 because only called when box fits
    private double getBoxDensity(Box b) {
        return ((double) b.getWeight()) / (b.getLength(true)*(b.getWidth(true)));
    } 

    //deletes all reference of previous placement except for if boxes are still forced (and to where)
    private void reset() {
        unplaceable.clear();
        for (Warehouse w : warehouses) {
            for (Truck t : w.getTrucks()) {
                for (Box b: t.getBoxes()) {
                    b.setInWarehouse();
                    w.addBox(b);
                }
                t.getBoxes().clear();
                t.clearWeight();
            }
        }
    }
    public void printSummary() {
        for (Warehouse w : warehouses) {
            w.arrangeBoxes();
            System.out.println("=== Warehouse: " + w.getId() + " ===");
            for (Truck t : w.trucks) {
                System.out.println(t.getId() + " weight: " + t.getWeight() + "/" + t.getMaxWeight());
                for (Box placed : t.getBoxes()) {
                    System.out.println("  - " + placed + " at (" + placed.getXPos(true) + ", " + placed.getYPos(true) + ")");
                }
            }
            System.out.println("Remaining unplaced in " + w.getId() + ": " + w.boxes.size());
            for (Box rem : w.boxes) {
                System.out.println("  * " + rem);
            }
        }
    }
}
