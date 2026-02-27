public class Vector {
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
