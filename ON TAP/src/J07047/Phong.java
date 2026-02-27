package J07047;

public class Phong {
    private String id, loai;
    private double dongia, phucvu;

    public Phong(String id, String loai, double dongia, double phucvu) {
        this.id = id;
        this.loai = loai;
        this.dongia = dongia;
        this.phucvu = phucvu;
    }

    public String getId() {
        return id;
    }

    public String getLoai() {
        return loai;
    }

    public double getDongia() {
        return dongia;
    }

    public double getPhucvu() {
        return phucvu;
    }
}
