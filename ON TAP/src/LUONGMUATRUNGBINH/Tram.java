package LUONGMUATRUNGBINH;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Tram {
    private  String name, id;
    private Date start, end;
    private double gio = 0.0, tong  = 0.0;

    public Tram(int t, String name, String start, String end, double tong) throws ParseException {
        this.id = String.format("T%02d", t);
        this.name = name;
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        Date s = sdf.parse(start), e = sdf.parse(end);
        double tmp = (e.getTime() - s.getTime()) * 1.0 / (1000 * 60 * 60);
        this.gio = tmp;
        this.tong = tong;
    }
    public void add(String start, String end, double tong) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        Date s = sdf.parse(start), e = sdf.parse(end);
        double tmp = (e.getTime() - s.getTime()) * 1.0 / (1000 * 60 * 60);
        this.gio += tmp;
        this.tong += tong;
    }
    public double getAvg(){
//        System.out.println(this.tong + " " + this.gio);
        return this.tong / this.gio;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + String.format("%.2f", this.getAvg());
    }
}
