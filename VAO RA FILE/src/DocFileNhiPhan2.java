import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.LinkedHashSet;

public class DocFileNhiPhan2 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("DAYSO.DAT"));
            ArrayList<Integer> ds = (ArrayList<Integer>)in.readObject();
            LinkedHashSet<Integer> s = new LinkedHashSet<>();
            for(Integer x : ds){
            if(check(x))
                s.add(x);
        }
        for(int x : s)
            System.out.println(x);
    }
    public static boolean check(int x){
        int a = 0, cnt = 0, b = x;
        while(x != 0){
            a = a * 10 + x % 10;
            cnt++;
            x /= 10;
        }
        return b == a && cnt >= 3;
    }
}
