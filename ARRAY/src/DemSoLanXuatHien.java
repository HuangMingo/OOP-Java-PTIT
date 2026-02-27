import java.util.*;
public class DemSoLanXuatHien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int q = 1; q <= t; q ++){
            int n = sc.nextInt();
            Map<Integer, Integer> ma = new LinkedHashMap<>();
            while(n > 0) {
                int x = sc.nextInt();
                if (ma.get(x) == null)
                    ma.put(x, 1);
                else {
                    ma.put(x, ma.get(x) + 1);
                }
                n--;
            }
            System.out.printf("Test %d: \n", q);
            for(int x : ma.keySet()){
                System.out.printf("%d xuat hien %d lan\n", x, ma.get(x));
            }
        }
    }


}
