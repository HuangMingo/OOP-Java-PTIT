import java.io.*;
import java.util.*;
public class SoKhacNhauTrongFile1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.txt"));
        HashMap<Integer, Integer> map = new HashMap<>();
        while(sc.hasNext()){
            String s = sc.next();
            try{
                int x = Integer.parseInt(s);
                map.put(x, map.getOrDefault(x, 0) + 1);
            } catch (NumberFormatException e) {
            }
        }
        for(int x : map.keySet()){
            System.out.printf("%d %d\n", x, map.get(x));
        }
    }
}
