import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<NhanVien> l = new ArrayList<>();
        while(t-- > 0){
            l.add(new NhanVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        Collections.sort(l, new Comparator<NhanVien>() {
            @Override
            public int compare(NhanVien o1, NhanVien o2) {
               int[] a = o1.getNgaySinh();
               int[] b = o2.getNgaySinh();
               if(a[2] != b[2])
                   return Integer.compare(a[2], b[2]);
               if(a[1] != b[1])
                   return Integer.compare(a[1], b[1]);
               if(a[0] != b[0])
                   return Integer.compare(a[0], b[0]);
               return 0;
            }
        });
        for(NhanVien it : l)
            System.out.println(it);
    }
}
