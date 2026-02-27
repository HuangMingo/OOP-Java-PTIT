package HOADON1;

public class HoaDon {
    private String id, tenhang;
    private long soLuong, giamgia, thanhtien;
    public HoaDon(String id,  String  tenhang, long soLuong, long donggia) {
        this.tenhang = tenhang.trim();
        this.id = id.trim();
        this.soLuong = soLuong;
        this.thanhtien = soLuong * donggia;
        if(soLuong >= 150){
            this.giamgia = 50 * this.thanhtien / 100;
        }
        else if(soLuong >=100){
            this.giamgia = 30 * this.thanhtien / 100;
        }
        else if(soLuong >= 50){
            this.giamgia = 15 * this.thanhtien / 100;
        }
        else this.giamgia = 0;
        this.thanhtien -= this.giamgia;
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %d", id, tenhang, giamgia, thanhtien);
    }
}
