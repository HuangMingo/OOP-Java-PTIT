package TINHGIO;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<Gamthu> a = new ArrayList<>();
        while(t-- > 0){
            String id = sc.nextLine(), name = sc.nextLine(), start = sc.nextLine(), end = sc.nextLine();
            a.add(new Gamthu(id, name, start, end));
        }
        a.sort(new Comparator<Gamthu>() {
            @Override
            public int compare(Gamthu o1, Gamthu o2) {
                return Double.compare(o2.tinhgio(), o1.tinhgio());
            }
        });
        for(Gamthu x : a)
            System.out.println(x);
    }
}
