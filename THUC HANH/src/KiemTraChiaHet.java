import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.*;

public class KiemTraChiaHet {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SONGUYEN.IN"));
        sc.nextLine();
        BigInteger s7 = new BigInteger("7");
        BigInteger s13 = new BigInteger("13");
        while(sc.hasNext()){
                BigInteger n = new BigInteger(sc.next());
                if(n.mod(s7).equals( new BigInteger("0")) && n.mod(s13).equals( new BigInteger("0")))
                    System.out.println("Both");
                else if(n.mod(s7).equals( new BigInteger("0")))
                    System.out.println("Div 7");
                else if(n.mod(s13).equals( new BigInteger("0")))
                    System.out.println("Div 13");
                else
                    System.out.println("None");
        }
    }
}