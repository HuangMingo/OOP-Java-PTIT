public class MatHang {
    public static int cnt = 1;
    private String name, donVi, id;
    private int giaMua, giaBan, loiNhuan;
    public MatHang(String name, String donVi, int giaMua, int giaBan){
        this.id = String.format("MH%03d", cnt++);
        this.name = name;
        this.donVi = donVi;
        this.giaMua = giaMua;
        this.giaBan = giaBan;
        this.loiNhuan = giaBan - giaMua;
    }

    public int getLoiNhuan() {
        return loiNhuan;
    }
    @Override
    public String toString(){
        return this.id + " " + this.name + " " + this.donVi + " " + this.giaMua + " " + this.giaBan + " " + this.getLoiNhuan();
    }
}
