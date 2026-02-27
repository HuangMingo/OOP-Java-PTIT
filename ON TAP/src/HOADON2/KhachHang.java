package HOADON2;

public class KhachHang {
    private String id, name, gt, ns, addr;

    public KhachHang(int id, String name, String gt, String ns, String addr) {
        this.id = String.format("KH%03d", id);
        this.name = name;
        this.gt = gt;
        this.ns = ns;
        this.addr = addr;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGt() {
        return gt;
    }

    public String getNs() {
        return ns;
    }

    public String getAddr() {
        return addr;
    }
}
