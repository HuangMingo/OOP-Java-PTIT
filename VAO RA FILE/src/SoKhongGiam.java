import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class SoKhongGiam {
    public static boolean check(int x){
        if(x < 10)
            return false;
        String s = String.valueOf(x);
        for(int i = 0; i < s.length() - 1; i++){
            if(s.charAt(i) > s.charAt(i + 1))
                return false;
        }
        return true;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream in2 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ArrayList<Integer> ds1 = (ArrayList<Integer>)in1.readObject();
        ArrayList<Integer> ds2 = (ArrayList<Integer>)in2.readObject();
        int a[] = new int[10000];
        int b[] = new int[10000];
        for(Integer x : ds1){
            if(check(x))
                a[x] ++;
        }
        for(Integer x : ds2){
            if(check(x))
                b[x] ++;
        }
        for(int i = 0; i < 10000; i++){
            if(a[i] > 0){
                System.out.println(i + " " + a[i] + b[i]);
            }
        }
    }
}
