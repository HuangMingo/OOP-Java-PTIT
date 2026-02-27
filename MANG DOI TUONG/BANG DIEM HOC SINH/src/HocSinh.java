public class HocSinh {
    private String id, name, type;
    private double tb;
    public static int cnt = 1;

    @Override
    public String toString() {
        return String.format("%s %s %.1f %s", this.id, name, tb, type);
    }

    public double getTb() {
        return tb;
    }

    public HocSinh(String name, double tb){
        this.id = String.format("HS%02d", cnt++);
        this.name = name;
        this.tb = tb;
        if(tb >= 9)
            this.type = "XUAT SAC";
        else if(tb >= 8 && tb <= 8.9)
            this.type = "GIOI";
        else if(tb >= 7 && tb <= 7.9)
            this.type = "KHA";
        else if(tb >= 5 && tb <= 6.9)
            this.type = "TB";
        else if(tb < 5)
            this.type = "YEU";

    }


}
