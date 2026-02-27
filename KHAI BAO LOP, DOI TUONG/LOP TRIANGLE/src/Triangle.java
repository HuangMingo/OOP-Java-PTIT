public class Triangle {
    private Point a, b, c;
    public Triangle(Point a, Point b, Point c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public boolean valid(){
        double ab = a.distance(b), ac = a.distance(c), bc = b.distance(c);
        if(ab + ac > bc && ab + bc > ac && bc + ac > ab)
            return true;
        else
            return false;
    }
    public String getPerimeter(){
        double p = (a.distance(b) + b.distance(c) + a.distance(c));
        String ans = String.format("%.3f", p);
        return ans;
    }
}
