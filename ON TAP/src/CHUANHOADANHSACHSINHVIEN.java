import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class CHUANHOADANHSACHSINHVIEN {
    public static class SinhVien{
        private  String id, name, lop;
        private Date ns;
        private double gpa;

        public SinhVien(int id, String name, String lop, String ns, double gpa) throws ParseException {
            this.id = String.format("B20DCCN%03d", id);
            this.name = chuanHoa(name);
            this.lop = lop;
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            this.ns = sdf.parse(ns);
            this.gpa = gpa;
        }
        public String chuanHoa(String name){
            name = name.toLowerCase().trim();
            String[] w = name.split("\\s+");
            String ans = "";
            for(String x : w){
                ans += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
            }
            return ans.trim();
        }

        @Override
        public String toString() {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            return String.format("%s %s %s %s %.2f", id, name, lop, sdf.format(ns), gpa);
        }
    }
    public static void main(String[] args) throws FileNotFoundException, ParseException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<SinhVien> a = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            String name = sc.nextLine(),
                    lop = sc.nextLine(),
                    ns = sc.nextLine();
            Double gpa = Double.parseDouble(sc.nextLine());
            a.add(new SinhVien(i, name, lop, ns, gpa));
        }
        for(SinhVien x : a){
            System.out.println(x);
        }
    }
}
