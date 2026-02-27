
public class PhanSo {
    private long tu, mau;
    public PhanSo(long tu, long mau){
        this.tu = tu;
        this.mau = mau;
        rutGon();
    }
    public long gcd(long a, long b){
        while(b != 0){
            long c = a % b;
            a = b;
            b = c;
        }
        return a;
    }
    public long lcm(long a, long b){
        return a / gcd(a, b) * b;
    }
    public void rutGon(){
        long g = gcd(Math.abs(tu), Math.abs(mau));
        tu /= g;
        mau /= g;
    }
   public long getTu(){
        return tu;
   }

    public long getMau() {
        return mau;
    }
    public PhanSo add(PhanSo other){
        long msc = lcm(mau, other.getMau());
        long d = msc / mau, e = msc / other.mau;
        return new PhanSo(tu * d + other.getTu() * e, msc);
    }
}

