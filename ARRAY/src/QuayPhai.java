import java.util.*;
import java.lang.Math.*;
public class QuayPhai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            long[] a = new long[n];
            long minn = (long)1e18, x = 0;
            for(int i = 0; i < n; i ++){
                a[i] = sc.nextLong();
                if(a[i] < minn){
                    minn = a[i];
                    x = i;
                }
            }
            System.out.println(x);
        }
    }
}
