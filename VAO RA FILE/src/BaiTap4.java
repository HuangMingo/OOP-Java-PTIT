import java.io.*;
import java.util.*;

public class BaiTap4 {
    public static boolean check(String s){
        boolean check = false;
        for(int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i)))
                check = true;
            if(s.charAt(i) == '.' || s.charAt(i) == ',' || s.charAt(i) == '!' ||s.charAt(i) == '?' || s.charAt(i) == ':')
                return false;
        }
        return check;
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        TreeSet<String> l = new TreeSet<>();
        while(sc.hasNext()){
            String s = sc.next();
            if(check(s))
                l.add(s);
        }

        for(String s : l)
            System.out.println(s);
    }
}
