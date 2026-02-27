package J07036;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Scanner;
public class Main
{
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int t = Integer.parseInt(sc.nextLine());
        LinkedHashMap<String, SinhVien> m1 = new LinkedHashMap<>();
        while(t-- > 0){
            String id = sc.nextLine(),
                    name = sc.nextLine(),
                    lop = sc.nextLine(),
                    email = sc.nextLine();
            m1.put(id, new SinhVien(name, id, email, lop));
        }
        sc = new Scanner(new File("MONHOC.in"));
        t = Integer.parseInt(sc.nextLine());
        LinkedHashMap<String, MonHoc> m2 = new LinkedHashMap<>();
        while(t-- > 0){
            String id = sc.nextLine(),
                    name = sc.nextLine();
            int stc = Integer.parseInt(sc.nextLine());
            m2.put(id, new MonHoc(id, name, stc));
        }
        sc = new Scanner(new File("BANGDIEM.in"));
        t = Integer.parseInt(sc.nextLine());
        ArrayList<BangDiem> a = new ArrayList<>();
        while(t-- > 0){
            String svid = sc.next(), monid = sc.next(), diem = sc.nextLine();
            a.add(new BangDiem(m1.get(svid), m2.get(monid), diem));
        }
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
