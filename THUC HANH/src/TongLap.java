import java.math.BigInteger;
import java.util.*;

public class TongLap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        while(n.length() != 1){
            int sz = n.length();
            BigInteger a = new BigInteger(n.substring(0, sz / 2));
            BigInteger b = new BigInteger((n.substring(sz/2)));
            BigInteger c = a.add(b);
            System.out.println(c);
            n = String.valueOf(c);
        }

    }
}
