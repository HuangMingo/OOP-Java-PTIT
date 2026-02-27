

public class Polygon {
    private int n;
    private Point[] points = new Point[n];
    public Polygon(Point[] p){
        this.points =  p;
        this.n = p.length;
    }
    public String getArea(){
        double sum = 0;
        int size = points.length;
        for(int i = 0; i < size - 1; i++){
            Point a = points[i];
            Point b = points[i + 1];
            sum += a.getX() * b.getY() - b.getX() * a.getY();
        }
        double kq =  Math.abs(sum) / 2.0;
        return String.format("%.3f", kq);

    }
}
