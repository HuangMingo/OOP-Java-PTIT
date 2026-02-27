public class SinhVien {
    private String msv, ht, lop, birthDate;
    private double gpa;
    public void setThongTin( String ht, String lop, String birthDate, double gpa){
        this.msv = "B20DCCN001";
        this.ht = ht;
        this.lop = lop;
        this.birthDate = birthDate;
        this.gpa = gpa;
    }
    public String chuanHoaNs(String ns){
        String[] parts = ns.split("[/]");
        if(parts[0].length() == 1)
            parts[0] = "0" + parts[0];
        if(parts[1].length() == 1)
            parts[1] = "0" + parts[1];
        return parts[0] + "/" + parts[1] + "/" + parts[2];
    }
    public void print(){
        System.out.printf("%s %s %s %s %.2f", msv, ht, lop, birthDate, gpa);
    }
}
