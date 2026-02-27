public class NhanVien {
    private String id, name, gender, ngaySinh, diaChi, maSoThue, ngayKiHopDong;
    public static int cnt = 1;
    public NhanVien(String name, String gender, String ngaySinh, String diaChi, String maSoThue, String ngayKiHopDong){
        this.name = name;
        this.gender = gender;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
        this.maSoThue = maSoThue;
        this.ngayKiHopDong = ngayKiHopDong;
        this.id = String.format("000%02d", cnt++);
    }

    public int[] getNgaySinh() {
        String[] p = this.ngaySinh.split("/");
        int day = Integer.parseInt(p[0]);
        int month = Integer.parseInt(p[1]);
        int year = Integer.parseInt(p[2]);
        int a[] = new int[3];
        a[0] = day;
        a[1] = month;
        a[2] = year;
        return a;
    }
    public String toString(){
        return String.format("%s %s %s %s %s %s %s", this.id, this.name, this.gender, this.ngaySinh, this.diaChi, this.maSoThue, this.ngayKiHopDong);
    }
}
