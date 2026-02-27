import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;
public class TachDoiVaTinhTong {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        String s = sc.nextLine();
        while(s.length() > 1){
            int n = s.length();
            BigInteger a  = new BigInteger(s.substring(0, n / 2)), b = new BigInteger(s.substring(n / 2));
            a = a.add(b);
            System.out.println(a);
            s = String.valueOf(a);
        }
    }
}
