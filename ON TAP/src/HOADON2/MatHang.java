package HOADON2;

public class MatHang {
    private String id, name, dvt;
    private long giamua, giaban;

    public MatHang(int id, String name, String dvt, long giamua, long giaban) {
        this.id = String.format("MH%03d", id);
        this.name = name;
        this.dvt = dvt;
        this.giamua = giamua;
        this.giaban = giaban;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDvt() {
        return dvt;
    }

    public long getGiamua() {
        return giamua;
    }

    public long getGiaban() {
        return giaban;
    }
}
