import java.util.Scanner;

public class SinhVien {
    public static int cnt;
    private String id, name, lop, ngaySinh;
    private double gpa;
    public SinhVien(){
        this.id = "";
        this.name = "";
        this.lop = "";
        this.ngaySinh  = "";
        this.gpa = 0;
    }
    public void nhap(Scanner sc){
        this.id = String.format("B20DCCN%03d", ++cnt);
        this.name = chuanHoa(sc.nextLine());
        this.lop = sc.nextLine();
        this.ngaySinh = chuanHoaNgaySinh(sc.nextLine());
        this.gpa = Double.parseDouble(sc.nextLine());
    }
    public String chuanHoa(String s){
        s = s.trim();
        String[] p = s.split("\\s+");
        String ans = "";
        for(int i = 0; i < p.length; i++){
            String t1 = String.valueOf(p[i].charAt(0)).toUpperCase();
            String t2 = p[i].substring(1).toLowerCase();
            ans += t1 + t2 + " ";
        }
        return ans;
    }
    public String chuanHoaNgaySinh(String ns){
        ns = ns.trim();
        String[] p = ns.split("/");
        String ans = "";
        for(int i = 0; i < p.length - 1; i++){
           if(p[i].length() == 1){
               ans += "0";
           }
           ans += p[i];
           ans += "/";
        }
        ans += p[2];
        return ans;
    }
    public double getGpa(){
        return this.gpa;
    }
    public String toString(){
        return String.format("%s %s %s %s %.2f", this.id, this.name, this.lop, this.ngaySinh, this.gpa);
    }

}
