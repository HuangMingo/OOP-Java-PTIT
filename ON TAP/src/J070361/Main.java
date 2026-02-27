package J070361;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main
{
    public static class SinhVien{
        private String name, id, email, lop;

        public SinhVien(String name, String id, String email, String lop) {
            this.name = chuanHoa(name.trim());
            this.id = id;
            this.email = email;
            this.lop = lop;
        }
        public String chuanHoa(String s){
            String[] w = s.toLowerCase().split("\\s+");
            String ans = "";
            for(String x : w)
                ans += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
            return ans.trim();
        }
        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }

        public String getEmail() {
            return email;
        }

        public String getLop() {
            return lop;
        }
    }
    public static class MonHoc{
        private String id, name;
        private int stc;

        public MonHoc(String id, String name, int stc) {
            this.id = id;
            this.name = name;
            this.stc = stc;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getStc() {
            return stc;
        }
    }
    public static class BangDiem{
        private SinhVien sinhVien;
        private MonHoc monHoc;
        private String diem;

        public BangDiem(SinhVien sinhVien, MonHoc monHoc, String diem) {
            this.sinhVien = sinhVien;
            this.monHoc = monHoc;
            this.diem = diem;
        }

        public SinhVien getSinhVien() {
            return sinhVien;
        }

        public MonHoc getMonHoc() {
            return monHoc;
        }

        public String getDiem() {
            return diem;
        }

        @Override
        public String toString() {
            return String.format("%s %s %s %s %s",
                    this.sinhVien.getId(), this.sinhVien.getName(),
                    this.monHoc.getId(), this.monHoc.getName(), this.diem);
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int t = Integer.parseInt(sc.nextLine());
        HashMap<String, SinhVien> m1 = new HashMap<>();
        while(t-- > 0){
            String id = sc.nextLine(),
                    name = sc.nextLine(),
                    lop = sc.nextLine(),
                    email = sc.nextLine();
            m1.put(id, new SinhVien(name, id, email, lop));
        }
        sc = new Scanner(new File("MONHOC.in"));
        t = Integer.parseInt(sc.nextLine());
        HashMap<String, MonHoc> m2 = new HashMap<>();
        while(t-- > 0){
            String id = sc.nextLine(),
                    name = sc.nextLine();
            int stc = Integer.parseInt(sc.nextLine());
            m2.put(id, new MonHoc(id, name, stc));
        }
        sc = new Scanner(new File("BANGDIEM.in"));
        t = sc.nextInt();
        ArrayList<BangDiem> a = new ArrayList<>();
        while(t-- > 0){
            String svid = sc.next();
            String monid = sc.next();
            String diem = sc.next();
            a.add(new BangDiem(m1.get(svid), m2.get(monid), diem));
        }
        sc.nextLine();
        a.sort(new Comparator<BangDiem>() {
            @Override
            public int compare(BangDiem o1, BangDiem o2) {
                if(!o1.getMonHoc().getId().equals(o2.getMonHoc().getId()))
                    return o1.getMonHoc().getId().compareTo(o2.getMonHoc().getId());
                return o1.getSinhVien().getId().compareTo(o2.getSinhVien().getId());
            }
        });
        int q = Integer.parseInt(sc.nextLine());
        while(q-- > 0){
            String s = sc.nextLine();
            System.out.printf("BANG DIEM lop %s:\n", s);
            for(BangDiem x : a){
                if(x.getSinhVien().getLop().equals(s))
                    System.out.println(x);
            }
        }
        sc.close();
    }
}
