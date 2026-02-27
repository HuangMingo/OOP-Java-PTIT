package J07035;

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
            String id = sc.nextLine(), name = sc.nextLine(), lop = sc.nextLine(),
            email = sc.nextLine();
            m1.put(id, new SinhVien(id, name, lop, email));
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
            String[] w = sc.nextLine().trim().split("\\s+");
            String svid = w[0], mhid = w[1];
            String diem = w[2];
            a.add(new BangDiem(m1.get(svid), m2.get(mhid), diem));
        }
        a.sort(new Comparator<BangDiem>() {
            @Override
            public int compare(BangDiem o1, BangDiem o2) {
                if(o1.getDiem() != o2.getDiem())
                     return Double.compare(o2.getDiem(), o1.getDiem());
                else
                    return o1.getSv().getId().compareTo(o2.getSv().getId());
            }
        });
        int q = Integer.parseInt(sc.nextLine());
        while(q-- > 0){
            String id = sc.nextLine();
            System.out.printf("BANG DIEM MON %s:\n", m2.get(id).getName());
            for(BangDiem x : a)
                if(x.getMh().getId().equals(id)) {
                    System.out.println(x);

                }
        }
        sc.close();
    }
}
