public class MatHang {
    private String id, name, loai;
    private double giaBan, giaMua;
    public static int cnt = 1;
    public MatHang(String name, String loai, double giaMua, double giaBan ){
        this.name = name;
        this.id = String.valueOf(cnt++);
        this.loai = loai;
        this.giaBan = giaBan;
        this.giaMua = giaMua;
    }
    public double getLoiNhuan(){
        return this.giaBan - this.giaMua;
    }
    public String toString(){
        return String.format("%s %s %s %.2f", this.id,this.name,this.loai ,this.getLoiNhuan());
    }
}
