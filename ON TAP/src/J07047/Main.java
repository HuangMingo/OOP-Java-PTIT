package J07047;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException, ParseException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int t =Integer.parseInt(sc.nextLine());
        LinkedHashMap<String, Phong> m1 = new LinkedHashMap<>();
        while(t-- >0){
            String[] w = sc.nextLine().split("\\s+");
            String id = w[0], loai = w[1];
            double dongia = Double.parseDouble(w[2]),
                    phucvu = Double.parseDouble(w[3]);
            m1.put(id, new Phong(id, loai, dongia, phucvu));

        }
        t = Integer.parseInt(sc.nextLine());

        ArrayList<KhachHang> a = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            String name = sc.nextLine(),
                    maphong = sc.nextLine(),
                    ngayden = sc.nextLine(),
                    ngaydi = sc.nextLine();
            Phong x = m1.get(maphong.substring(2, 3));
            a.add(new KhachHang(i, name, maphong, ngayden, ngaydi, x));

        }
        a.sort(new Comparator<KhachHang>() {
            @Override
            public int compare(KhachHang o1, KhachHang o2) {
                return Long.compare(o2.getSongay(), o1.getSongay());
            }
        });
        for(KhachHang x : a)
            System.out.println(x);
    }
}
