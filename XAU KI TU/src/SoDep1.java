import java.util.*;
public class SoDep1 {
    public static boolean check(String s){
        String t = "";
        for(int i = s.length() - 1; i >= 0; i--){
            char c = s.charAt(i);
            t += s.charAt(i);
            if(((int)c & 1) == 1)
                return false;
        }
//        System.out.println(1);
        if(s.compareTo(t) != 0)
            return false;
//        System.out.println(2);
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t -- > 0){
            String s = sc.nextLine();
            if(check(s))
                System.out.println("YES");
            else
                System.out.println("NO");
        }

    }
}
