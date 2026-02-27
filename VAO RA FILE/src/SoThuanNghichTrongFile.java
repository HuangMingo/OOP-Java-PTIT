import java.io.*;
import java.util.*;

public class SoThuanNghichTrongFile {
    public static boolean thuanNghich(int n){
        int a = n, b = 0, sz = 0;
        while(n != 0){
            int num = n % 10;
            sz++;
            b = b * 10 + num;
            if(num % 2 == 0)
                return false;
            n /= 10;
        }
        return sz % 2 == 1 && sz > 1 && b == a;
    }
    public static boolean binarySearch( ArrayList<Integer> a, int x){
        int l = 0, r = a.size() - 1;
        while(l < r){
            int m = (l + r) / 2;
            if(a.get(m) == x){
                return true;
            }
            else if(a.get(m) < x)
                l = m + 1;
            else if(a.get(m) > x)
                r = m - 1;
        }
        return false;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream in2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a =  (ArrayList<Integer>) in1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>) in2.readObject();
        int[] map = new int[1000005];
        for(Integer n : a){
            map[n]++;
        }
        TreeSet<Integer> set = new TreeSet<>();
        for(Integer n : b){
            if(thuanNghich(n) == true && binarySearch(a, n)){
                map[n] ++;
                set.add(n);
            }
        }
        for(Integer n : set)
            System.out.println(n + " " + map[n] + "\n");

    }
}
