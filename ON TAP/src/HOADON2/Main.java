package HOADON2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KH.in"));
        int t = Integer.parseInt(sc.nextLine());
        TreeMap<String, KhachHang> m1 = new TreeMap<>();
        for(int i = 1; i <= t; i++){
            String name = sc.nextLine(),
                    gt = sc.nextLine(),
                    ns = sc.nextLine(),
                    addr = sc.nextLine();
            KhachHang s = new KhachHang(i, name, gt, ns, addr);

            m1.put(s.getId(), s);
        }
        sc = new Scanner(new File("MH.in"));
        TreeMap<String, MatHang> m2 = new TreeMap<>();
        t = Integer.parseInt(sc.nextLine());
        for(int i = 1; i <= t; i++){
            String name = sc.nextLine(),
                    dvt = sc.nextLine();
            long giamua = Long.parseLong(sc.nextLine()),
                    giaban = Long.parseLong(sc.nextLine());
            MatHang s = new MatHang(i, name, dvt, giamua, giaban);
            m2.put(s.getId(), s);
        }
        sc = new Scanner(new File("HD.in"));
        ArrayList<HoaDon> a = new ArrayList<>();
        t = Integer.parseInt(sc.nextLine());
        for(int i = 1; i <= t; i++){
            String khid = sc.next(), mhid = sc.next();
            long cnt = Long.parseLong(sc.next());
            a.add(new HoaDon(i, m1.get(khid), m2.get(mhid), cnt));
        }
        for(HoaDon x : a)
            System.out.println(x);

    }
}
