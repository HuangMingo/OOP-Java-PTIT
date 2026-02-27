import java.util.*;
public class XauDoiXung {
    public static String check (String s){
        int l = 0, r = s.length() - 1, cnt = 0;
        while(l <= r){
            if(s.charAt(l) != s.charAt(r)){
                cnt ++;
            }
            l ++;
            r--;
        }
        if(cnt == 1 || cnt == 0 && s.length() % 2 == 1)
            return "YES";
        else return "NO";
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
