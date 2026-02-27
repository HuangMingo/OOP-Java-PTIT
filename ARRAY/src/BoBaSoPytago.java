import java.util.*;
public class BoBaSoPytago {
    static boolean binary_search(long[] a, int l, int r, long k){
        while(l < r){
            long x = a[l] + a[r];
            if(x < k){
                l ++;
            }
            else if (x == k)
                return true;
            else
                r --;

        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            long[] a = new long[n];
            for(int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
                a[i] *= a[i];
            }
            Arrays.sort(a);
            String check = "NO";
            for(int i = 0; i < n; i++){
                if (binary_search(a, 0, i - 1, a[i])) {
                    check = "YES";
                    break;
                }
            }
            System.out.println(check);
        }
    }
}
