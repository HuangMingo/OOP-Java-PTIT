package HOADON2;

public class HoaDon {
    private String id;
    private  KhachHang khachHang;
    private MatHang matHang;

    private long cnt, thanhtien;

    public HoaDon(int id, KhachHang khachHang, MatHang matHang, long cnt) {
        this.id = String.format("HD%03d", id);
        this.khachHang = khachHang;
        this.matHang = matHang;
        this.cnt = cnt;
        this.thanhtien = cnt * matHang.getGiaban();
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s %s %d %d %d %d", id, khachHang.getName(),
                khachHang.getAddr(),
                matHang.getName(), matHang.getDvt(),
                matHang.getGiamua(), matHang.getGiaban(),cnt,  thanhtien);
    }
}
