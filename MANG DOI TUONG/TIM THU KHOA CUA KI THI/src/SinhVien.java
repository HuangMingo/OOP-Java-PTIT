public class SinhVien {
    public static int cnt = 1;
    private String id, name, ngaySinh;
    private double  dm1, dm2, dm3, tongDiem;
    public SinhVien(String name, String ngaySinh, double dm1, double dm2, double dm3){
        this.name = name;
        this.id = String.valueOf(cnt++);
        this.dm1 = dm1;
        this.dm2 = dm2;
        this.dm3 = dm3;
        this.ngaySinh = ngaySinh;
        this.tongDiem = dm1 + dm2 + dm3;
    }

    public double getTongDiem() {
        return tongDiem;
    }

    public String getId() {
        return id;
    }

    public String toString(){
        return String.format("%s %s %s %.1f", this.id, this.name, this.ngaySinh, this.tongDiem);
    }
}
