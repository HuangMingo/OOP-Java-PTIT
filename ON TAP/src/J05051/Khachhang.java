package J05051;

public class Khachhang {
    private String id;
    private long heso, tongtien;
    private double thanhtien, phutroi;

    public Khachhang(int id, String sd, long cu, long moi) {
        this.id = String.format("KH%02d", id);
        if(sd.equals("KD"))
            this.heso = 3;
        else if(sd.equals("NN"))
            this.heso = 5;
        else if(sd.equals("TT"))
            this.heso = 4;
        else if(sd.equals("CN"))
            this.heso = 2;
        this.thanhtien = (double)((moi - cu) * this.heso * 550);
        if(moi - cu > 100)
            this.phutroi = this.thanhtien;
        else if(moi - cu >= 50)
            this.phutroi = (this.thanhtien * 35)/ 100;
        else {
            this.phutroi = 0;
        }
        this.tongtien = Math.round(this.thanhtien) + Math.round(this.phutroi);
    }

    @Override
    public String toString() {
        return String.format("%s %d %d %d %d", this.id, this.heso, Math.round(this.thanhtien), Math.round(this.phutroi), this.tongtien);
    }

    public String getId() {
        return id;
    }

    public long getHeso() {
        return heso;
    }

    public double getThanhtien() {
        return thanhtien;
    }

    public long getTongtien() {
        return tongtien;
    }

    public double getPhutroi() {
        return phutroi;
    }
}
