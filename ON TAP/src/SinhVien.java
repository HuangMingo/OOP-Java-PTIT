public class SinhVien {
    private String id, name, lop, ns;
    private double gpa;

    public SinhVien(String id, String name, String lop, String ns, double gpa) {
        this.id = id;
        this.name = name;
        this.lop = lop;
        this.ns = ns;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLop() {
        return lop;
    }

    public String getNs() {
        return ns;
    }

    public double getGpa() {
        return gpa;
    }
}
