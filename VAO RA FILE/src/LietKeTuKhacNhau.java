import java.io.*;
import java.util.*;

public class LietKeTuKhacNhau {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.txt"));
        TreeMap<String, Integer> m = new TreeMap<>();
        while(sc.hasNext()){
            String s = sc.next();
            m.put(s.toLowerCase(), 0);
        }
        for(String x : m.keySet())
            System.out.println(x);
    }
}
