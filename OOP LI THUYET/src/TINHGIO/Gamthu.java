package TINHGIO;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Gamthu {
    private String id, name;
    Date start, end;

    public Gamthu(String id, String name, String start, String end) throws ParseException {
        this.id = id;
        this.name = name;
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        this.start = sdf.parse(start);
        this.end = sdf.parse(end);
    }
    public double tinhgio(){
        double phutchoi = (this.end.getTime() - this.start.getTime()) / (1000 * 60);
        return phutchoi;
    }
    public String chuyen(){
        int gio = (int)(this.tinhgio() / 60) ;
        int phut = (int)this.tinhgio() % 60;
        return String.format("%d gio %d phut", gio, phut);
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", id, name, this.chuyen());
    }
}
