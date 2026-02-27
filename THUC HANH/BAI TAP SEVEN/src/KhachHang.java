public class KhachHang {
    private String id, name, dicChi, date;
    private int quantity;
    private SanPham sanPham;
    public static int cnt = 1;
    public KhachHang(String name, String dicChi, SanPham sanPham, int quanity, String date){
        this.name = name;
        this.dicChi = dicChi;
        this.sanPham = sanPham;
        this.quantity = quanity;
        this.date = date;
        this.id = String.format("KH%02d", cnt++);
    }
    public String ngayBaoHanh(){
        String[] p = this.date.split("/");
        int BH = sanPham.getBaoHanh();
        int namBH = BH / 12;
        int thangBH = BH % 12;
        int nam = Integer.parseInt(p[2]) + namBH;
        int thang = Integer.parseInt(p[1]) + thangBH;
        return  p[0] + "/" + String.format("%02d", thang) +"/" + String.format("%d", nam);
    }

    public String getId() {
        return id;
    }
    public String toString(){
        return this.id + " " + this.name + " " + this.dicChi + " " + this.sanPham.getId()
                + " " + String.format("%d ", this.quantity * this.sanPham.getGiaBan())+ this.ngayBaoHanh();
    }
}
