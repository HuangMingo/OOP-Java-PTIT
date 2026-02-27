import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

public class SOTHUANNGHICHTRONGFILE {
    public static boolean check(int x){
        int sz = 0, num = 0, a = x;
        while(a != 0){
            int b = a % 10;
            if(b % 2 == 0)
                return false;
            num = num * 10 + b;
            sz ++;
            a /= 10;
        }
        if(sz % 2 == 0 || sz == 1)
            return false;
        if(x == num)
            return true;
        return false;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream in2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a = (ArrayList<Integer>) in1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>) in2.readObject();
        int cnt = 0;
        HashMap<Integer, Integer> h1 = new HashMap<>();
        HashMap<Integer, Integer> h2 = new HashMap<>();
        TreeMap<Integer, Integer> m = new TreeMap<>();
        for(Integer x : a) {
            if (check(x)){
                h1.put(x, h1.getOrDefault(x, 0) + 1);
            }
        }
        for(Integer x : b) {
            if (check(x)){
                h2.put(x, h2.getOrDefault(x, 0) + 1);
            }
        }

        for(Integer x : h2.keySet()){
           if(h1.get(x) != null){
               m.put(x, h1.get(x)  + h2.get(x));
           }
        }
        for(Integer x : m.keySet()){
            if(cnt == 10)
                break;
            System.out.println(x + " " + m.get(x));
            cnt++;
        }
        in1.close();
        in2.close();
    }
}
