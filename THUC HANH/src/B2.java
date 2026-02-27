import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;

public class B2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DAYSO.in"));
        sc.nextLine();
        BigInteger a = sc.nextBigInteger();
        BigInteger sum = a, mins = a, maxs = a;

        while(sc.hasNext()){
            BigInteger t = sc.nextBigInteger();
            sum = sum.add(t);
            mins = mins.min(t);
            maxs = maxs.max(t);
        }
        System.out.println(mins);
        System.out.println(maxs);
        System.out.println(sum);
    }
}
