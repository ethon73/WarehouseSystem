public class Box {
    private String id;
    private BoxType type;
    private int weight;
    private int xPos, yPos;
    private Truck inTruck;
    private boolean shippable;
   
    public Box(String id, char type, int weight) {
        this.id = id;
        this.type = Main.boxDict.get(Character.toUpperCase(type));
        this.weight = weight;
        shippable = true;
    }
    public Box(BoxType newType, String id, int weight) { //DisplaySystem Compatibilitiy
        this.id = id;
        this.type = newType;
        this.weight = weight;
        shippable = true;
    }
    public Box(String id, BoxType newType, int weight) { //ReceivingSystem Compatibilitiy
        this.id = id;
        this.type = newType;
        this.weight = weight;
        shippable = true;
    }

    public String getId() {return id;}
    public String getBoxId() {return id;} //for DisplaySystem Compatibility
    public String getBoxID() {return id;} //for ReceivingSystem Compatibility
    public int getWidth() {return type.getWidth();} //DisplaySystem switches dimensions, and since cant change code this is only called from Display
    public int getLength() {return type.getLength();} //DisplaySystem switches dimensions, and since cant change code this is only called from Display
    public int getWidth(boolean x) {return type.getWidth();} //need different parameter to distinguish placementSystem usgae from displaysystem
    public int getLength(boolean x) {return type.getLength();} //need different parameter to distinguish placementSystem usgae from displaysystem
    // public int getLength() {
    //     return inTruck == null ? type.getLength() : type.getWidth(); //because display system has trucks going horizontally wheres as we had placement vertical
    // }
    // public int getWidth() {
    //     return inTruck == null ? type.getWidth() : type.getLength();  //because display system has trucks going horizontally wheres as we had placement vertical
    // }
    public int getHeight() {return type.getHeight();}
    public int getWeight() {return weight;}
    public void setXPos(int x) {xPos = x;}
    public void setYPos(int y) {yPos = y;}
    public int getXPos(boolean x) {return xPos;} //need different parameter to distinguish placementSystem usgae from displaysystem
    public int getYPos(boolean x) {return yPos;} //need different parameter to distinguish placementSystem usgae from displaysystem
    public int getXPos() {return yPos;} //DisplaySystem switches dimensions, and since cant change code this is only called from Display
    public int getYPos() {return xPos;} //DisplaySystem switches dimensions, and since cant change code this is only called from Display
    public BoxType getType() {return type;}
    public Character getBoxType() {
        for (Character charType : Main.charBoxDict.keySet()) {
            if (Main.charBoxDict.get(charType).equals(type)) {
                return charType;
            }
        }
        return null;
    } //for DisplaySystem Compatibility
    public boolean getShippable() {return shippable;}
    public void setShippable(boolean status) {shippable = status;}
    public Truck getInTruck() {return inTruck;}
    public void setInTruck(Truck truck) {
        inTruck = truck;
    }
    public void setInWarehouse() {
        inTruck = null;
    }

    public void setPosition(int x, int y) { //for DisplaySystem Compatibility
        setXPos(x);
        setYPos(y);
    }

    @Override
    public String toString() {
        return id + " package in " + getWidth(true)+
        "x" + getLength(true) + "x"+getHeight()+
        " box / " + getWeight() + " grams";
    }
}