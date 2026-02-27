public class NhanVien {
    private String id, name, ngaySinh, diaChi, sdt, gender, mst, nkhd;
    public static int cnt = 1;
    public NhanVien(String name, String gender, String ngaySinh, String diaChi, String mst, String nkhd){
        this.id = String.format("000%02d", cnt++);
        this.name = name;
        this.gender = gender;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.mst = mst;
        this.nkhd = nkhd;
    }
    public String toString(){
        return String.format("%s %s %s %s %s %s %s", this.id, this.name,this.gender, this.ngaySinh, this.diaChi, this.mst, this.nkhd);
    }
}
