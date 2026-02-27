import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.TreeSet;

public class BaiTap3 {
    public static boolean soThuanNghich(int n){
        String s = String.valueOf(n), t = "";
        for(int i = s.length() - 1; i >= 0; i--){
            t += s.charAt(i);
        }
        if(s.compareTo(t) == 0 && s.length() >= 3)
            return true;
        return  false;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("DAYSO.DAT"));
        ArrayList<Integer> l = (ArrayList<Integer>) in.readObject();
        TreeSet<Integer> a = new TreeSet<>();
        for(Integer n : l){
            if(soThuanNghich(n))
                a.add(n);
        }
        for(Integer n : a)
            System.out.println(n);

    }
}
