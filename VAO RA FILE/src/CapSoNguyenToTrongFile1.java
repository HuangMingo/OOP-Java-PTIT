import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeMap;

public class CapSoNguyenToTrongFile1 {
    public static boolean nguyenTo(int n){
        for(int i = 2;i <= Math.sqrt(n); i++)
            if(n % i == 0)
                return false;
        return n > 1;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream in2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a = (ArrayList<Integer>) in1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>) in2.readObject();
        Collections.sort(a, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return Integer.compare(o1, o2);
            }
        });
        TreeMap<Integer, Integer> map = new TreeMap();
        for(Integer x : a){
            if(nguyenTo(x) && nguyenTo(1000000 - x) && !b.contains(1000000 - x) && a.contains(1000000 - x) && x < 1000000 - x)
                map.put(x, 1000000 - x);
        }
        for(Integer x : map.keySet()){
            System.out.printf("%d %d\n", x, map.get(x));
        }
    }
}
