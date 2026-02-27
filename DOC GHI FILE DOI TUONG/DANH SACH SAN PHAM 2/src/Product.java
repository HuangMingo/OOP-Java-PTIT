public class Product {
    private String id, name;
    private int giaBan, baoHanh;
    public Product(String id, String name, int giaBan, int baoHanh){
        this.id = id;
        this.name = name;
        this.giaBan = giaBan;
        this.baoHanh = baoHanh;
    }

    public int getGiaBan() {
        return giaBan;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return this.id + " " + this.name + " " + this.giaBan + " " + this.baoHanh;
    }
}
