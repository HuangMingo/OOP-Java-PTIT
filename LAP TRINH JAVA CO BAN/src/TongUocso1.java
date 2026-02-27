import java.util.*;
public class TongUocso1 {
    static final int nmax = 2000005;
    static int[] spf = new int[nmax];
//    Smallest prime factor
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for(int i = 2; i <nmax; i++)
            spf[i] = i;
        for(int i = 2; i * i < nmax; i++){
            if(spf[i] == i)
            for(int j = i * i; j < nmax; j += i)
                spf[j] = i;
        }
        int t = sc.nextInt();
        long ans = 0;
        while(t -- > 0){
            int n = sc.nextInt();
            long sum = 0;
           while(n > 1){
               int p = spf[n];
               sum += p;
               n /= p;
           }
            ans += sum;
        }
        System.out.print(ans);
    }
}
