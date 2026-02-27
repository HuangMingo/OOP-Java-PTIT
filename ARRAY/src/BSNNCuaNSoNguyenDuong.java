import java.util.Scanner;
public class BSNNCuaNSoNguyenDuong {
    public static long gcd(long a, long b){
        while(b != 0){
            long c = a % b;
            a = b;
            b = c;
        }
        return a;
    }
    public static long lcm(long a, long b){
        return a / gcd(a, b) * b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t= sc.nextInt();
        while(t > 0){
            long n = sc.nextInt(), ans = 1;
            for(long i = 2; i <= n; i++){
                ans = lcm(ans, i);
            }
            System.out.println(ans);
            t--;
        }
    }
}