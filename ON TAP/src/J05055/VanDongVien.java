package J05055;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VanDongVien{
    private String id, name;
    private int tuoi, rank;
    private Date thanhtich, thoigianchay, uutien;
    public VanDongVien(int id, String name, String ngaysinh, String s, String e) throws ParseException {
        this.id = String.format("VDV%02d", id);
        this.name = name.trim();
        long u;
        this.tuoi = 2021 - Integer.parseInt(ngaysinh.split("/")[2]);
        if(this.tuoi >= 32)
            u = 3;
        else if(this.tuoi >= 25)
            u = 2;
        else if(this.tuoi >= 18)
            u = 1;
        else u = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        this.thoigianchay = tinhgio((sdf.parse(e).getTime() - sdf.parse(s).getTime()) /1000);
        this.uutien = tinhgio(u);
        this.thanhtich = tinhgio((sdf.parse(e).getTime() - sdf.parse(s).getTime())/ 1000- u);
    }
    public Date tinhgio(long t) throws ParseException {
        long gio = t / 3600;
        long m = (t - gio * 3600) / 60;
        long s = (t- gio * 3600 - m * 60);
        String ans = String.format("%02d:%02d:%02d", gio, m, s);
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        return sdf.parse(ans);
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTuoi() {
        return tuoi;
    }

    public int getRank() {
        return rank;
    }

    public Date getThanhtich() {
        return thanhtich;
    }

    public Date getThoigianchay() {
        return thoigianchay;
    }

    public Date getUutien() {
        return uutien;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        return String.format("%s %s %s %s %s %d",
                this.id, this.name, sdf.format(this.thoigianchay), sdf.format(this.uutien),
                sdf.format(this.thanhtich), this.rank);
    }
}