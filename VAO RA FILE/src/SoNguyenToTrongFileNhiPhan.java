
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.TreeMap;

public class SoNguyenToTrongFileNhiPhan {

    public static boolean ngto(int n){
       for(int i = 2; i <= Math.sqrt(n); i++)
          if(n % i == 0)
               return false;
       return n > 1;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in =   new ObjectInputStream(new FileInputStream("SONGUYEN.in"));
        ArrayList<Integer> a = (ArrayList<Integer>)in.readObject();
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int i : a){
            if(ngto(i))
                map.put(i, map.getOrDefault(i, 0) + 1);
        }
        for(int i : map.keySet()){
            System.out.println(i + " " + map.get(i));
        }

    }
}
