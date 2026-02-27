import java.util.*;

public class Main {
    public static class Point3D {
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
    public static class Vector {
        public long x, y, z;
        public Vector(long x, long y, long z){
            this.x = x;
            this.y = y;
            this.z = z;
        }
        public long def(long a, long b, long c, long d){
            return a * d - b * c;
        }
        public Vector tichCoHuong(Vector b){
            Vector r = new Vector(def(this.y, this.z, b.y, b.z), def(this.x, this.z, b.x, b.z), def(this.x, this.y, b.x, b.y));
            return r;
        }
        public long tichVoHuong(Vector b){
            return this.x * b.x + this.y * b.y + this.z * b.z;
        }

    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            Point3D p1 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p2 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p3 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());
            Point3D p4 = new Point3D(sc.nextInt(),sc.nextInt(),sc.nextInt());

            if(Point3D.check(p1,p2,p3,p4)){
                System.out.println("YES");
            } else{
                System.out.println("NO");
            }
        }
    }
}
