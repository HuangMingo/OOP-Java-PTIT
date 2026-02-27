package J07047;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class KhachHang {
    private String id, name, maphong;
    private Date ngayden, ngaydi;
    private long songay;
    private double tongtien;
    private Phong phong;

    public KhachHang(int id, String name, String maphong, String ngayden, String ngaydi, Phong phong) throws ParseException{
        this.id = String.format("KH%02d", id);
        this.name = name;
        this.maphong = maphong;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        this.ngayden = sdf.parse(ngayden);
        this.ngaydi = sdf.parse(ngaydi);
        this.songay = ((this.ngaydi.getTime() - this.ngayden.getTime()) / (1000 * 60 * 60 * 24));
        this.phong = phong;
        if(this.songay == 0)
            this.tongtien = this.phong.getDongia();
        else
            this.tongtien = this.songay * this.phong.getDongia();

        double chiphi = this.phong.getPhucvu();

        if(this.songay >= 10 && this.songay < 20)
            this.tongtien -= this.tongtien * 0.02;
        else if(this.songay >= 20 && this.songay <= 30)
            this.tongtien -= this.tongtien * 0.04;
        else if(this.songay > 30)
            this.tongtien -= this.tongtien * 0.06;
        double phucvu = this.phong.getPhucvu() * this.tongtien;
        this.tongtien = this.tongtien + phucvu;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %.2f", this.id, this.name, this.maphong, this.songay, this.tongtien);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMaphong() {
        return maphong;
    }

    public Date getNgayden() {
        return ngayden;
    }

    public Date getNgaydi() {
        return ngaydi;
    }

    public long getSongay() {
        return songay;
    }

    public double getTongtien() {
        return tongtien;
    }

    public Phong getPhong() {
        return phong;
    }
}
