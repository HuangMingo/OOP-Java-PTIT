import java.util.*;
public class XauNhiPhan {
    static long[] a = new long[93];
    public static char Find(int n, long k){
        if(n == 1 )
            return '0';
        if(n == 2)
            return '1';
        if(k <= a[n - 2])
            return Find(n - 2, k);
        else
            return Find(n - 1, k - a[n - 2]);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        a[1] = a[2] = 1;
        for(int i = 3; i <= 92; i++){
            a[i] = a[i - 1] + a[i - 2];
        }
        int t = sc.nextInt();
        while(t -- > 0){
            int n = sc.nextInt();
            long k = sc.nextLong();
            System.out.println(Find(n, k));
        }
    }
}
