import java.util.*;
public class SoDep3 {
    static String nt = "2357";
    public static String check(String s){
        int n = s.length();
        for(int i = 0; i < n; i++){
           if(nt.indexOf(s.charAt(i)) == -1)
               return "NO";
            if(s.charAt(i) != s.charAt(n - i - 1))
                return "NO";
        }
        return "YES";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            System.out.println(check(s));

        }
    }
}
