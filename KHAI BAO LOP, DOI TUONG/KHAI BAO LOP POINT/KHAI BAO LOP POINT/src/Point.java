import java.lang.*;
public class Point {
    private double x, y;
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX(){
        return x;
    }

    public double getY() {
        return y;
    }
    public double distance(Point secondPoint){
        return Math.sqrt((secondPoint.getX() - x) * (secondPoint.getX() - x)
                + (secondPoint.getY() - y) * (secondPoint.getY() - y));
    }
}
