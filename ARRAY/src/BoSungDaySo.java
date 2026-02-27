import java.util.*;
import java.lang.Math.*;
public class BoSungDaySo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dp = new int[201];
        int maxn = 0;
        for(int i = 1; i <= n; i++){
            int x = sc.nextInt();
            dp[x] = 1;
            maxn = Math.max(x, maxn);
        }
        boolean check = true;
        for(int i = 1; i <= maxn; i++){
            if(dp[i] == 0){
                System.out.printf("%d\n", i);
                check = false;
            }

        }
        if(check == true)
            System.out.println("Excellent!");
    }
}
