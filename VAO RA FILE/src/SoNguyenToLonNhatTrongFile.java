import java.io.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeMap;

public class SoNguyenToLonNhatTrongFile {
    public static boolean nguyenTo(int x){
        for(int i = 2; i <= Math.sqrt(x); i++)
            if(x % i == 0)
                return false;
        return x > 1;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> list = (ArrayList<Integer>) in.readObject();
        TreeMap<Integer, Integer> map = new TreeMap<>(Collections.reverseOrder());
        for(Integer x : list){
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        int cnt = 10;
        for(Integer it : map.keySet()){
            if(cnt == 0) break;
            if(nguyenTo(it) == true) {
                System.out.printf("%d %d\n", it, map.get(it));
                cnt --;
            }

        }
    }
}
