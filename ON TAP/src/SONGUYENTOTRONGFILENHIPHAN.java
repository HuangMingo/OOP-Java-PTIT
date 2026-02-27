import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.TreeMap;

public class SONGUYENTOTRONGFILENHIPHAN {
    public static boolean snt(int x){
        for(int i = 2; i <= (int)Math.sqrt(x); i++){
            if(x % i == 0)
                return false;

        }
        return x > 1;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        TreeMap<Integer, Integer> m1 = new TreeMap<>(), m2 = new TreeMap<>();
        ObjectInputStream ois1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a = (ArrayList<Integer>) ois1.readObject(),
                b = (ArrayList<Integer>) ois2.readObject();
        for(Integer x : a){
            if(snt(x))
                m1.put(x, m1.getOrDefault(x, 0) + 1);
        }
        for(Integer x : b){
            if(snt(x))
                m2.put(x, m1.getOrDefault(x, 0) + 1);
        }
        for(Integer x : m1.keySet()){
            if(m2.get(x) != null){
                System.out.println(x + " " + m1.get(x) + " " + m2.get(x));
            }
        }
    }
}
