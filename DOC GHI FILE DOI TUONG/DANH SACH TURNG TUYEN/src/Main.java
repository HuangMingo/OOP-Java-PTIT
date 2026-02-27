import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        ArrayList<ThiSinh> a = new ArrayList<>();
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0){
            a.add(new ThiSinh(sc.nextLine(), sc.nextLine(), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine()), Double.parseDouble(sc.nextLine())));

        }
        int chiTieu = sc.nextInt();
        Collections.sort(a, new Comparator<ThiSinh>() {
            @Override
            public int compare(ThiSinh o1, ThiSinh o2) {
                return Double.compare(o2.getDiem(), o1.getDiem());
            }
        });
        double diemChuan = a.get(chiTieu - 1).getDiem();
        System.out.printf("%.1f\n", diemChuan);
        for(ThiSinh it : a){
            System.out.printf("%s ", it);
            if(Double.compare(it.getDiem(), diemChuan) >= 0)
                System.out.println("TRUNG TUYEN");
            else
                System.out.println("TRUOT");
        }

    }
}
