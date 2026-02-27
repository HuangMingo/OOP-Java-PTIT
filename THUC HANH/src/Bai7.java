import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.*;

public class Bai7 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        BigInteger tong = new BigInteger("0");
        BigInteger tich = new BigInteger("1");
        HashMap<String, Integer> m = new HashMap<>();
        while(sc.hasNext()){
            String s = sc.next();
            m.put(s, 0);
        }
        for(String it : m.keySet()){
            BigInteger a = new BigInteger(it);
            tong = tong.add(a);
            tich = tich.multiply(a);
//            System.out.println(it);
        }
        System.out.println(tong);
        System.out.println(tich);
    }
}
