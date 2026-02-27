package J05056;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class VDV {
    private String id, name;
    Date thucte, thanhtich, uutien;
    int rank;

    public VDV(int id, String name, String bod, String s, String e) throws ParseException {
        this.id = String.format("VDV%02d", id);
        this.name = name;
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        long u, chay = (sdf.parse(e).getTime() - sdf.parse(s).getTime())/1000,
        tuoi = 2021 - Long.parseLong(bod.split("/")[2]) ;
        this.thucte = sdf.parse(tinhgio(chay));
        if(tuoi >= 32)
            u = 3;
        else if(tuoi >= 25)
            u = 2;
        else if(tuoi >= 18)
            u = 1;
        else u = 0;
        this.uutien = sdf.parse(tinhgio(u));
        this.thanhtich = sdf.parse(tinhgio(chay - u));
    }
    public String tinhgio(long t){
        long h = t / 3600,
                m = (t - h * 3600) / 60,
                s = t - h * 3600 - m * 60;
        return String.format("%02d:%02d:%02d", h, m, s);

    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        return String.format("%s %s %s %s %s %d",
                id, name, sdf.format(thucte),sdf.format(uutien), sdf.format(thanhtich), this.rank );
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Date getThucte() {
        return thucte;
    }

    public Date getThanhtich() {
        return thanhtich;
    }

    public Date getUutien() {
        return uutien;
    }

    public int getRank() {
        return rank;
    }
}
