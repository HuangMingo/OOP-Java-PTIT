public class Point {
    private double x, y;
    public Point(double x, double y){
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
    public double distance(Point other){
        return Math.sqrt((this.x - other.x) * (this.x - other.x) + (this.y - other.y) * (this.y - other.y));
    }
    public String getAreaCircle(Point b, Point c){
        double ab = this.distance(b);
        double ac = this.distance(c);
        double bc = b.distance(c);
        double p = (ab + ac + bc) / 2;
        if(ab + ac > bc && ab + bc > ac && ac + bc > ab){
            double s = Math.sqrt(p * (p - ab) * (p - ac) * (p - bc));
            double r = (ab * ac * bc) / (4 * s);
            return String.format("%.3f", r * r * Math.PI);
        }
        else
            return "INVALID";
    }
}
