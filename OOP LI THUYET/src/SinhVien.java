public class SinhVien {
    private String maSinhVien, hoTen, lop;
    private double gpa;
    public SinhVien(String maSinhVien, String hoTen, String lop, double gpa){
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        this.lop = lop;
        this.gpa = gpa;
    }
    public double getGpa(){
        return gpa;
    }
    public String getName(){
        return hoTen;
    }
    @Override
    public String toString (){
        return this.maSinhVien + " " + this.hoTen + " " + this.lop + " " + String.format("%.2f", this.gpa);
    }
}
