import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Bai4 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        long sum = 0;
        while(sc.hasNext()){
            String s = sc.next();
            try{
                long num = Long.parseLong(s);
                if(num > Integer.MAX_VALUE)
                    sum += num;
            } catch (NumberFormatException e) {

            }
        }
        System.out.println(sum);
    }
}
