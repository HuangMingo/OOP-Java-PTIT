package HOADON1;

public class SanPham {
    private String id, name;
    private int gia1, gia2;

    public SanPham(String id, String name, int gia1, int gia2) {
        this.id = id.trim();
        this.name = name.trim();
        this.gia1 = gia1;
        this.gia2 = gia2;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getGia1() {
        return gia1;
    }

    public int getGia2() {
        return gia2;
    }
}
