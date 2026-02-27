public class SanPham {
    private String id, name;
    private int giaBan, baoHanh;
    public SanPham(String id, String name, int giaBan, int baoHanh){
        this.id = id;
        this.name = name;
        this.giaBan = giaBan;
        this.baoHanh = baoHanh;
    }

    public String getId() {
        return id;
    }

    public int getBaoHanh() {
        return baoHanh;
    }

    public int getGiaBan() {
        return giaBan;
    }
}
