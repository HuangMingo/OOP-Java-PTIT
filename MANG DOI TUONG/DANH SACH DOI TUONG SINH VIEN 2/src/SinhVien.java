import java.util.Locale;

public class SinhVien {
    public static int cnt = 1;
    private String id, name, dOB, lop;
    private double gpa;
    public SinhVien(String name, String lop, String dOB, double gpa){
        this.name = chuanHoaTen(name);
        this.lop = lop;
        this.dOB = chuanHoaNgaySinh(dOB);
        this.gpa = gpa;
        this.id = String.format("B20DCCN%03d", cnt++);
    }
    public String chuanHoaTen(String s){
        s = s.trim();
        String[] p = s.split("\\s+");
        String ans = "";
        for(String it : p){
            it = it.toLowerCase();
            String tmp = String.valueOf(it.charAt(0)).toUpperCase();
            ans += tmp + it.substring(1) + " ";
        }
        return ans;
    }
    public String chuanHoaNgaySinh(String ns){
        String[] p = ns.split("/");
        String ans = "";
        for(int i = 0; i < p.length - 1; i++){
            if(p[i].length() == 1){
                ans += "0";
            }
            ans += p[i] +"/";
        }
        return ans + p[2];
    }
    public String toString(){
        return String.format("%s %s %s %s %.2f", this.id, this.name, this.lop, this.dOB, this.gpa);
    }
}
