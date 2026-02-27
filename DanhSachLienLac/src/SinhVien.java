public class SinhVien {
    private String msv, ht, lop, email, sdt;
    public void setThongtin(String msv, String ht, String lop, String email, String sdt){
        this.msv = msv;
        this.ht = ht;
        this.email = email;
        this.sdt = sdt;
    }
    public String chuanHoasdt(String sdt){
        sdt = "0" + sdt;
        return sdt;
    }
    publib
}
