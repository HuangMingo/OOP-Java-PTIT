public class SinhVien {
    private String id, name, lop, email;

    public SinhVien(String id, String name, String lop, String email) {
        this.id = id;
        this.name = name;
        this.lop = lop;
        this.email = email;
    }

    public String getKhoa() {
        return this.lop.substring(1, 3);
    }

    @Override
    public String toString() {
        return this.id + " " + this.name + " " + this.lop + " " + this.email;
    }
}
