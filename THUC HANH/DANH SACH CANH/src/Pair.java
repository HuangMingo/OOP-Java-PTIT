public class Pair <K, V>{
    private int x, y;
    public Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public String toString(){
        return "(" + this.x + "," + this.y + ")";
    }
}
