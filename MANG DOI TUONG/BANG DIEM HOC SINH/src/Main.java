import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<HocSinh> a = new ArrayList<>();
        while(t-- > 0){
            String n = sc.nextLine();
            double tong = 0;
            for(int i = 0; i <10; i++){
                if(i <= 1)
                    tong += sc.nextDouble() * 2;
                else tong += sc.nextDouble();
            }
            sc.nextLine();
            a.add(new HocSinh(n,Math.round(tong / 12 * 10) / 10.0));

        }
        Collections.sort(a, new Comparator<HocSinh>() {
            @Override
            public int compare(HocSinh o1, HocSinh o2) {
                return Double.compare(o2.getTb(), o1.getTb());
            }
        });
        for(HocSinh x : a)
            System.out.println(x);
    }
}
