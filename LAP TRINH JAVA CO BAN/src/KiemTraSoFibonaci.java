import java.util.Scanner;
import java.lang.Math;
public class KiemTraSoFibonaci {
    static long[] f = new long[100];
    public static boolean fibonaci(long n){
        f[1] = 0;
        f[2] = 1;
        if(n == 1 || n == 0)
            return true;
        for(int i = 3; i <= 92; i++) {
            f[i] = f[i - 1] + f[i - 2];
            if (f[i] == n)
                return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        while(t > 0){
            long n = sc.nextLong();
            if(fibonaci(n))
                System.out.println("YES");
            else
                System.out.println("NO");
            t--;
        }
    }
}
