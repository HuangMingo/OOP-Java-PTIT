import java.util.Arrays;
import java.util.Scanner;
public class CAPSOCOTONGBANGK {
    public static int upperBound(int[] a, int l, int r, int k){
        int ans = r;
        while(l < r){
//            System.out.println(l + " " + r);
            int m = (l + r) / 2;
            if(a[m] <= k){
                l = m + 1;
            }
            else if(a[m] > k){
                ans = Math.min(ans, m);
                r = m;
            }
        }
        return ans;
    }
    public static int lowerBound(int[] a, int l, int r, int k){
        int ans = r;
        while(l < r){
//            System.out.println(l + " " + r);
            int m = (l + r) / 2;
            if(a[m] < k){
                l = m + 1;
            }
            else if(a[m] >= k){
                ans = Math.min(ans, m);
                r = m;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt(), k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            Arrays.sort(a);
//            System.out.println(lowerBound(a, 2, 4, 6 - 1));
            long ans = 0;
            for (int i = 0; i < n; i++) {
                int x = lowerBound(a, i + 1, n, k - a[i]),
                        y = upperBound(a, i + 1, n, k - a[i]);
                ans += y - x;

            }
            System.out.println(ans);
        }

    }

}