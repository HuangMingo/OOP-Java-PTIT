package J05055;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<VanDongVien> a = new ArrayList<>(), b = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            String name = sc.nextLine(),
                    ngaysinh = sc.nextLine(),
                    xuatphat = sc.nextLine(),
                    dich = sc.nextLine();
            a.add(new VanDongVien(i, name, ngaysinh, xuatphat, dich));
            b.add(new VanDongVien(i, name, ngaysinh, xuatphat, dich));
        }
        b.sort(new Comparator<VanDongVien>() {
            @Override
            public int compare(VanDongVien o1, VanDongVien o2) {
                return o1.getThanhtich().compareTo(o2.getThanhtich());
            }
        });
        for(VanDongVien x : a){
            for(int i = 0; i < b.size(); i++){
                if(x.getThanhtich().equals(b.get(i).getThanhtich())) {
                    x.setRank(i + 1);
                    break;
                }
            }
        }
        for(VanDongVien x : a)
            System.out.println(x);
    }
}
