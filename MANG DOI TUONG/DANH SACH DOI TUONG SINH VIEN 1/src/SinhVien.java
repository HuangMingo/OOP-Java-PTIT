public class SinhVien {
    public static int cnt = 1;
    private String id, fullName, lop, ngaySinh;
    private double gpa;
    public SinhVien (String fullName, String lop, String ngaySinh, double gpa){
        this.id = String.format("B20DCCN%03d", cnt++);
        this.fullName = fullName;
        this.lop = lop;
        this.gpa = gpa;
        this.ngaySinh = chuanHoa(ngaySinh);
    }
    public String chuanHoa(String s){
        String[] parts = s.split("/");
        if(parts[0].length() == 1)
            parts[0] = "0" + parts[0];
        if(parts[1].length() == 1)
            parts[1] = "0" + parts[1];
        return parts[0] + "/" + parts[1] + "/" + parts[2];
    }
    public String toString(){
        return this.id + " " + this.fullName + " " + this.lop + " " + this.ngaySinh + " " + String.format("%.2f", this.gpa);
    }

}
