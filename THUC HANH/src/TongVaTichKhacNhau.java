import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.HashMap;

import java.util.Scanner;

public class TongVaTichKhacNhau {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        HashMap<String, Integer> m = new HashMap<>();
        BigInteger tong = new BigInteger("0"), tich = new BigInteger("1");
        while(sc.hasNext()){
            String s = sc.next();
            if(m.containsKey(s) == true)
                continue;
            else{
                m.put(s, 1);
                BigInteger a = new BigInteger(s);
                tong = tong.add(a);
                tich = tich.multiply(a);
//                System.out.println(a);
            }


        }
        System.out.println(tong);
        System.out.println(tich);

    }
}
