public class SoPhuc {
    private int x, y;
    public SoPhuc(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }
    public SoPhuc tongSoPhuc(SoPhuc s){
        return new SoPhuc(this.x + s.getX(), this.y + s.getY());
    }
    public SoPhuc tichSoPhuc(SoPhuc s){
        return new SoPhuc(this.x * s.getX() - this.y * s.getY(), this.x * s.getY() + this.y * s.getX());
    }
    public SoPhuc c(SoPhuc s){
        return this.tongSoPhuc(s).tichSoPhuc(this);
    }
    public SoPhuc d(SoPhuc s){
        return this.tongSoPhuc(s).tichSoPhuc(this.tongSoPhuc(s));
    }
    public String toString(){
        return String.format("%d + %di", this.x, this.y);
    }
}
