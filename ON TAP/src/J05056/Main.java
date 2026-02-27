package J05056;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<VDV> a = new ArrayList<>(), b  = new ArrayList<>();
        for(int i= 1; i <= t; i++){
            String name = sc.nextLine(),
                    bod = sc.nextLine(),
                    s = sc.nextLine(),
                    e = sc.nextLine();
            a.add(new VDV(i, name, bod, s, e));
            b.add(new VDV(i, name, bod, s, e));
        }
        a.sort(new Comparator<VDV>() {
            @Override
            public int compare(VDV o1, VDV o2) {
                return o1.getThanhtich().compareTo(o2.getThanhtich());
            }
        });
        for(int i = 0; i < a.size(); i++){
            if( i > 0 &&  a.get(i).getThanhtich().equals(a.get(i-1).getThanhtich()))
                a.get(i).setRank(i);
            else a.get(i).setRank(i + 1);

        }
        for(VDV x : a)
            System.out.println(x);
    }
}