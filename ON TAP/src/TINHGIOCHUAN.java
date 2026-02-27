import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class TINHGIOCHUAN {
    public static class MonHoc{
        private String id, name;

        public MonHoc(String id, String name) {
            this.id = id.trim();
            this.name = name.trim();
        }
    }
    public static class GiangVien{
        private String id, name;
        public GiangVien(String id, String name) {
            this.id = id.trim();
            this.name = name.trim();
        }

        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }
    }
    public static class GioChuan{
        private MonHoc mh;
        private GiangVien gv;
        private double gio;

        public GiangVien getGv() {
            return gv;
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc1 = new Scanner(new File("MONHOC.in"));
        Scanner sc2 = new Scanner(new File("GIANGVIEN.in"));
        Scanner sc3 = new Scanner(new File("GIOCHUAN.in"));
        LinkedHashMap<String, MonHoc> a = new LinkedHashMap<>();
        LinkedHashMap<String, GiangVien> b = new LinkedHashMap<>();
        LinkedHashMap<String, Double> c = new LinkedHashMap<>();
        int n = Integer.parseInt(sc1.nextLine());
        while(n-- > 0){
            String id = sc1.next(), name = sc1.nextLine();
            a.put(id, new MonHoc(id, name));
        }
        n = Integer.parseInt(sc2.nextLine());
        while(n--  > 0){
            String id = sc2.next(), name = sc2.nextLine();
            b.put(id, new GiangVien(id, name));
        }
        n = Integer.parseInt(sc3.nextLine());
        while(n -- > 0){
            String id1 = sc3.next(), id2 = sc3.next();
            double giochuan =Double.parseDouble(sc3.next());
            c.put(id1, c.getOrDefault(id1, 0.0) + giochuan);

        }
        for(String x : c.keySet())
            System.out.println(b.get(x).getName() + " " + String.format("%.2f", c.get(x)));
        sc1.close();
        sc2.close();
        sc3.close();
    }

}
