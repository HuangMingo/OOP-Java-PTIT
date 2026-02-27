
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<SinhVien> l = new ArrayList<>();
        while(t-- > 0){
            SinhVien x = new SinhVien();
            x.nhap(sc);
            l.add(x);
        }
        Collections.sort(l, new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                return Double.compare(o2.getGpa(), o1.getGpa());
            }
        });
        for(SinhVien it : l)
            System.out.println(it);
    }
}
