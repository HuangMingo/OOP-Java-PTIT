import java.math.BigInteger;
import java.util.*;
public class Chiahet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            BigInteger c = BigInteger.valueOf(0);
            if(a.mod(b).equals(c) || b.mod(a).equals(c) == true)
                System.out.println("YES");
            else
                System.out.println("NO");
        }
    }
}
