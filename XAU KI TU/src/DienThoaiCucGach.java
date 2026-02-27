import java.util.*;
public class DienThoaiCucGach {
    public static String check(String s){
        String tmp = "";
        for(int i = s.length() - 1; i >= 0; i--)
            tmp += s.charAt(i);
        if(tmp.equals(s) == true)
            return "YES";
        else return "NO";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            s = s.toUpperCase();
            String s1 = "";
            for(int i = 0; i < s.length(); i++){
               char c = s.charAt(i);
               if("ABC".indexOf(c) != -1)
                   s1 += "2";
               else if("DEF".indexOf(c) != -1)
                   s1 += "3";
               else if("GHI".indexOf(c) != -1)
                   s1 += "4";
               else if("JKL".indexOf(c) != -1)
                   s1 += "5";
               else if("MNO".indexOf(c) != -1)
                   s1 += "6";
               else if("PQRS".indexOf(c) != -1)
                   s1 += "7";
               else if("TUV".indexOf(c) != -1)
                   s1 += "8";
               else if("WXYZ".indexOf(c) != -1)
                   s1 += "9";
            }
            System.out.println(check(s1));
//            System.out.println(s1);
        }

    }
}
