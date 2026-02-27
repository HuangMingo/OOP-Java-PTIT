public class Point3D {
    private int x, y, z;
    public Point3D(int x, int y, int z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    public Point3D vector(Point3D b){
        return new Point3D(b.getX() - this.getX(), b.getY() - this.getY(), b.getZ() - this.getZ());
    }
    public static boolean check(Point3D a, Point3D b, Point3D c, Point3D d){
        Vector ab = new Vector(b.x - a.x, b.y - a.y, b.z - a.z);
        Vector ac = new Vector(c.x - a.x, c.y - a.y, c.z - a.z);
        Vector bc = new Vector(c.x - b.x, c.y - b.y, c.z - b.z);
        Vector h = ab.tichCoHuong(ac);
        return h.tichVoHuong(bc) == 0;
    }
}

