import java.util.ArrayList;

public class Truck {
    private String id;
    private int width, length, height;
    private int weight, maxWeight;
    private ArrayList<Box> boxes;
   
    public Truck(String id, int width, int length, int height, int maxWeight) {
        this.id = id;
        this.width = width;
        this.length = length;
        this.height = height;
        this.maxWeight = maxWeight;
        weight = 0;
        boxes = new ArrayList<>();
    }
    public Truck(int length, int width, int maxWeight, int height, String id) {
        this.id = id;
        this.width = width;
        this.length = length;
        this.height = height;
        this.maxWeight = maxWeight;
        weight = 0;
        boxes = new ArrayList<>();
    }
   
    public boolean addBox(Box b) {
        boxes.add(b);
        weight += b.getWeight();
        return true;
    }
    public void removeBox(Box b) {
        boxes.remove(b);
        weight -= b.getWeight();
    }
    public boolean canFit(Box b) {
        if (b.getHeight() > height) {return false;}
        if (b.getWeight() + weight > maxWeight) {return false;}

        //creates 2D Grid to check
        boolean[][] grid = new boolean[length][width];
        for (Box p : boxes) {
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
                    return true;
                }
            }
        }
        return false;
    }
   
    public String getId() {return id;}
    public String getTruckId() {return id;} //for DisplaySystem Compatibility
    public String getTruckID() {return id;} //for ReceivingSystem Compatibility
    public int getWidth() {return width;} //DisplaySystem switches dimensions, and since cant change code this is only called from Display
    public int getLength() {return length;} //DisplaySystem switches dimensions, and since cant change code this is only called from Display
    public int getWidth(boolean x) {return width;} //need different parameter to distinguish placementSystem usgae from displaysystem
    public int getLength(boolean x) {return length;}
    public int getHeight() {return height;}
    public int getWeight() {return weight;}
    public int getMaxWeight() {return maxWeight;}
    public ArrayList<Box> getBoxes() {return boxes;}
    public ArrayList<Box> getBoxesOnTruck() {return boxes;} //for DisplaySystem Compatibility
    public boolean addBox(Box b, int x, int y) { //for DisplaySystem Compatibility
        boxes.add(b);
        weight += b.getWeight();
        return true;
    }


    //for display system
    public int[] findFirstFit(Box box) {
        return new int[] {box.getXPos(), box.getYPos()};
    }

    int[] findFirstFit(Box box, Box ignoredBox) {
        return findFirstFit(box);
    }
    // public boolean canFit(Box box, int x, int y){
    //     return canFit(box, x, y, null);
    // }

    // private boolean canFit(Box box, int x, int y, Box ignoredBox) {
    //     if (box == null || x < 0 || y < 0) {
    //         return false;
    //     }
    //     int boxLength = box.getLength();
    //     int boxWidth = box.getWidth();
    //     int boxHeight = box.getHeight();

    //     // Check truck dimensions
    //     if (boxLength > length || boxWidth > width) {
    //         return false;
    //     }

    //     // Check truck height
    //     if (boxHeight > height) {
    //         return false;
    //     }

    //     // Check maximum weight
    //     long resultingWeight = (long) weight + box.getWeight();
    //     if (ignoredBox != null && boxes.contains(ignoredBox)) {
    //         resultingWeight -= ignoredBox.getWeight();
    //     }
    //     if (resultingWeight > maxWeight) {
    //         return false;
    //     }

    //     // Check whether the box fits within the truck boundaries
    //     if ((long) x + boxLength > length || (long) y + boxWidth > width) {
    //         return false;
    //     }

    //     // Check whether the box overlaps with existing boxes
    //     for (Box existing : boxes) {
    //         if (existing == ignoredBox) {
    //             continue;
    //         }

    //         int existingX = existing.getXPos();
    //         int existingY = existing.getYPos();

    //         int existingLength = existing.getLength();
    //         int existingWidth = existing.getWidth();

    //         boolean overlaps =
    //                 x < (long) existingX + existingLength &&
    //                         (long) x + boxLength > existingX &&
    //                         y < (long) existingY + existingWidth &&
    //                         (long) y + boxWidth > existingY;

    //         if (overlaps) {
    //             return false;
    //         }
    //     }
    //     return true;
    // }
}

