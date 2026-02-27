import java.util.HashMap;
import java.util.Scanner;
public class UocSochiaHetCho2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            HashMap<Integer, Integer> m = new HashMap<>();
            int n = sc.nextInt();
            int i = 2, u2 = 0, uoc = 1;
            while(i * i <= n) {
                if(n % i == 0){
                    int mu = 0;
                    while(n % i == 0){
                        mu ++;
                        n /= i;
                    }
                    m.put(i, mu);
                }
                i ++;
            }
            if(n != 1)
                m.put(n, 1);
            long res;
            if(m.get(2) == null)
                res = 0;
            else
                res = m.get(2);
            m.remove(2);
            for(int it : m.keySet())
                res *= (m.get(it) + 1);
            System.out.println(res);
        }
    }
}
