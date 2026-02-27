import java.util.Scanner;
import static java.lang.Math.*;
public class TinhLuyThua {
    static long mod = (long) 1e9 + 7;
    public static long binpow(long a, long b){
        if(b == 0)
            return 1;
        long half = binpow(a, b / 2);
        if(b % 2 == 0)
            return (half % mod) * (half % mod) % mod;
        else
            return ((half % mod) * (half % mod)) % mod * (a % mod) % mod;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a, b;
        while(true){
            a = sc.nextLong();
            b = sc.nextLong();
            if(a == 0 && b == 0)
                break;
            System.out.println(binpow(a, b));
        }
    }
}
