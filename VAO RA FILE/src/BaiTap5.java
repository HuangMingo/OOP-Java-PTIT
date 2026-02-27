import java.io.*;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.TreeSet;

public class BaiTap5 {
    public static boolean check(int n){
        String s = String.valueOf(n);
        int m = s.length();
        if(m < 2)
            return false;
        for(int i = 0; i < m - 1; i++){
            if(s.charAt(i + 1) < s.charAt(i))
                return false;
        }
        return true;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream in2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a = (ArrayList<Integer>) in1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>) in2.readObject();
        TreeSet<Integer> set = new TreeSet<>();
        int[] cnt1 = new int[10000];
        int[] cnt2 = new int[10000];
        for(Integer n : a){
            if(check(n)) {
                cnt1[n]++;
                set.add(n);
            }
        }
        for(Integer n : b){
            if(check(n)) {
                cnt2[n]++;
                set.add(n);
            }
        }
        for(int x : set){
            System.out.printf("%d %d %d\n", x, cnt1[x], cnt2[x]);
        }
    }
}
