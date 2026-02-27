public class MatHang {
    private String name, id, group;
    public static int cnt = 1;
    private double giaMua, giaBan;
    private double loiNhuan;
    public MatHang(String name, String group, double giaMua, double giaBan){
        this.name = name;
        this.group = group;
        this.giaMua = giaMua;
        this.giaBan = this.giaBan;
        this.id = String.format("MH%02d", cnt++);
        this.loiNhuan =giaBan - giaMua;
    }

    public double getLoiNhuan() {
        return loiNhuan;
    }

    public String toString (){
        return this.id + " " + this.name + " " + this.group + " " + String.format("%.2f", this.loiNhuan);
    }
}
