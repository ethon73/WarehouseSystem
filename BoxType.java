public class BoxType {
    private int width, length, height;
    private int count;
    
    public BoxType(int width, int length, int height){
        this.width = width;
        this.length = length;
        this.height = height;
        count = 0;
    }

    public int getWidth() {return width;}
    public int getHeight() {return height;}
    public int getLength() {return length;}

    public void incrementTypeCount() {count++;}
    public void decrementTypeCount() {count--;}
    
}