package J05051;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Khachhang> a = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            String sd = sc.nextLine();
            int cu = Integer.parseInt(sc.nextLine()),
                    moi = Integer.parseInt(sc.nextLine());
            a.add(new Khachhang(i, sd, cu, moi));
        }
        a.sort(new Comparator<Khachhang>() {
            @Override
            public int compare(Khachhang o1, Khachhang o2) {
                return Long.compare(o2.getTongtien(), o1.getTongtien());
            }
        });
        for(Khachhang x : a)
            System.out.println(x);
    }

}
