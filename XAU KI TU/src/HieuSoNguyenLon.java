//import java.math.BigInteger;
import java.math.BigInteger;
import java.util.Scanner;
public class HieuSoNguyenLon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            BigInteger a = sc.nextBigInteger();
            BigInteger b = sc.nextBigInteger();
            if(a.compareTo(b) == -1){
                BigInteger c = b;
                b = a;
                a = c;
            }
            BigInteger ans = a.subtract(b).abs();
            if(ans.toString().length() < a.toString().length()){
                int m = a.toString().length() - ans.toString().length();
                while(m-- > 0)
                    System.out.printf("0");
            }
            System.out.println(ans);


        }
    }
}
