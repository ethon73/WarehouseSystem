import java.util.ArrayList;

public class Warehouse {
    public ArrayList<Box> boxes;
    public ArrayList<Truck> trucks;
    private int length, width;
    private int id;

    public Warehouse(int length, int width, int id) {
        this.id = id;
        this.width = width;
        this.length = length;
        boxes = new ArrayList<>();
        trucks = new ArrayList<>();
    }

    public int getId() {return id;}
    public int getWarehouseID() {return id;} //for compatibility with ReceivingSystem
    public int getWidth() {return width;}
    public int getLength() {return length;}

    public boolean addBox(Box b) {
        boxes.add(b);
        return true;
    }
    public void addTruck(Truck t) {
        trucks.add(t);
    }
    public void removeBox(Box b) {
        boxes.remove(b);
    }
    public void removeTruck(Truck t) {
        trucks.remove(t);
    }

    public ArrayList<Truck> getTrucks() {return trucks;}
    public ArrayList<Box> getBoxes() {return boxes;}
    public Truck findTruck(String id) {
        for (Truck t : trucks) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }
    public Box findBox(String id) {
        for (Box b : boxes) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }


    public void arrangeBoxes() {
        ArrayList<Box> placed = new ArrayList<>();
        for (Box b : boxes) {
            int[] coord = findFirstFit(b, placed);
            if (coord != null) {
                b.setXPos(coord[0]);
                b.setYPos(coord[1]);
                placed.add(b);
            }
        }
    }
    private int[] findFirstFit(Box b, ArrayList<Box> placedBoxes) {
        boolean[][] grid = new boolean[length][width];
        for (Box p : placedBoxes) {
            int startR = p.getYPos(true);
            int startC = p.getXPos(true);
            int pRows = p.getLength(true);
            int pCols = p.getWidth(true);
            for (int r = startR; r < startR + pRows && r < length; r++) {
                for (int c = startC; c < startC + pCols && c < width; c++) {
                    if (r >= 0 && c >= 0) {
                        grid[r][c] = true;
                    }
                }
            }
        }
        for (int r = 0; r <= length - b.getLength(true); r++) {
            for (int c = 0; c <= width - b.getWidth(true); c++) {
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
    
    public int[] findFirstFit(Box b) {
        if (boxes.contains(b)) {
            return new int[] {b.getXPos(true), b.getYPos(true)};
        }
        return findFirstFit(b, boxes);
    }
    public int[] findFirstFit(Box b, Box b2) {
        if (boxes.contains(b)) {
            return new int[] {b.getXPos(true), b.getYPos(true)};
        }
        return findFirstFit(b, boxes);
    }

}