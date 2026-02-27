public class SinhVien {
    public static int cnt = 1;
    private String name, lop, ngaySinh, id, gpa;
    public SinhVien(String name, String lop, String ngaySinh, double gpa){
        this.name = name;
        this.lop = lop;
        this.ngaySinh = chuanHoaNgaySinh(ngaySinh);
        this.gpa = String.format("%.2f", gpa);
        this.id  = String.format("B20DCCN%03d", cnt++);
    }
    public String chuanHoaNgaySinh(String s){
        String[] p = s.split("/");
        String ans = "";
        if(p[0].length() == 1)
            ans += "0";
        ans += p[0] + "/";
        if(p[1].length() == 1)
            ans += "0";
        ans += p[1] + "/";
        ans += p[2];
        return ans;
    }
    public String toString(){
        return this.id + " " + this.name + " " + this.lop + " " + " " + this.ngaySinh + " " + this.gpa;
    }

}
