import java.util.Scanner;
import static java.lang.Math.*;
public class UocSoNguyenToLonNhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            long n = sc.nextLong();
            long i = 2, ans = 0;
            while(i * i <= n){
                if(n % i == 0){
                    ans = max(ans, i);
                    while(n % i == 0){
                        n /= i;
                    }
                }
                i ++;
            }
            if(n > 1)
                ans = max(ans, n);
            System.out.println(ans);
            t--;
        }
    }
}
