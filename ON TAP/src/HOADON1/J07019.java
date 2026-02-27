package HOADON1;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeMap;

public class J07019 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc1 = new Scanner(new File("DATA1.in"));
        Scanner sc2 = new Scanner(new File("DATA2.in"));
        int t = Integer.parseInt(sc1.nextLine());
        TreeMap<String, SanPham> m = new TreeMap<>();
        while(t -- > 0){
            String id = sc1.nextLine(),
                    name = sc1.nextLine();
            int gia1 = Integer.parseInt(sc1.nextLine()),
                    gia2 = Integer.parseInt(sc1.nextLine());
            m.put(id, new SanPham(id, name, gia1, gia2));
        }
        ArrayList<HoaDon> a = new ArrayList<>();
        t = Integer.parseInt(sc2.nextLine());
        for(int i = 1; i <= t; i++){
            String[] s = sc2.nextLine().split("\\s+");
            String id = s[0];
            int cnt = Integer.parseInt(s[1]);
            char loai = id.charAt(2);
            String mahang = id.substring(0, 2);
            id = id + "-" +String.format("%03d", i);
            int dongia;
            if(loai == '1'){
                dongia = m.get(mahang).getGia1() ;
            }
            else dongia = m.get(mahang).getGia2();
            a.add(new HoaDon(id, m.get(mahang).getName(), cnt, dongia));
        }
        for(HoaDon x : a){
            System.out.println(x);
        }
        sc1.close();
        sc2.close();
    }
}
