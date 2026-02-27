import java.math.BigInteger;
import java.util.Scanner;
public class BoiSoChungNhoNhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            BigInteger c = a.divide(a.gcd(b));
            BigInteger lcm = c.multiply(b);
            System.out.println(lcm);
        }
        
    }
}
