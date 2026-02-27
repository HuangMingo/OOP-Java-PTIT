public class NhanVien {
    private String id, name, chucVu;
    private int lcb, snc;
    public NhanVien(String name, int lcb, int snc, String chucVu){
        this.id = "NV01";
        this.name = name;
        this.lcb = lcb;
        this.snc = snc;
        this.chucVu = chucVu;
    }
    public void print(){
        int luongThang = lcb * snc;
        int plus = 0;
        if(snc >= 25)
            plus = 20 * luongThang / 100;
        else if(snc >= 22  && snc < 25)
            plus = 10 * luongThang / 100;
        int phuCap = 0;
        if(chucVu.compareTo("GD") == 0){
            phuCap = 250000;
        }
        else if(chucVu.compareTo("PGD") == 0)
            phuCap = 200000;
        else if(chucVu.compareTo("TP") == 0)
            phuCap = 180000;
        else if(chucVu.compareTo("NV") == 0)
            phuCap = 150000;
        System.out.printf("%s %s %d %d %d %d\n", id, name, luongThang, plus, phuCap, luongThang + plus +phuCap);
//        System.out.println(this.chucVu);
    }
}
