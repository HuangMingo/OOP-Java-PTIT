public class SinhVien {
    private String id, name, lop, email;

    public SinhVien(String id, String name, String lop, String email) {
        this.id = id;
        this.name = name;
        this.lop = lop;
        this.email = email;
    }

    public String getLop() {
        return lop;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " " + name +  " " + lop +  " " + email;
    }
}
