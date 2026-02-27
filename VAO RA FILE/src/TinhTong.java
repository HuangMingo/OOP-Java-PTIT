import java.io.File;
import java.util.*;
import java.io.FileNotFoundException;
public class TinhTong {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("Data.txt"));
        long sum = 0;
        while(sc.hasNext()){
            String s = sc.next();
            try{
                int x = Integer.parseInt(s);
                sum += x;
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(sum);
    }
}
