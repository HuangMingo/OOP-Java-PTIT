public class Polygon {
    private Point[] p;
    public Polygon(Point[] p){
        this.p = p;
    }
    public String getArea(){
        int n = p.length;
        double s = 0;
        for(int i = 0; i < n; i++){
            s += p[i].getX() * p[(i + 1) % n].getY();
            s -= p[(i + 1) % n].getX() * p[i].getY();
        }
        return String.format("%.03f", Math.abs(s) * 0.5);
    }
}
