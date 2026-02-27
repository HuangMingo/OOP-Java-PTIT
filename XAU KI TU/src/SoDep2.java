import java.util.*;
public class SoDep2 {
    public static boolean check(String s){
        if(s.charAt((0)) != '8' || s.charAt(s.length() - 1) != '8')
            return false;
//        System.out.println(1);
        int sum = 0;
        String t = "";
        for(int i = s.length() - 1; i >= 0; i --){
            char c = s.charAt(i);
            sum += c - '0';
            t += c;
        }
        if(s.equals(t) == false)
            return false;
//        System.out.println(2);
        if(sum % 10 != 0)
            return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            if(check(s))
                System.out.println("YES");
            else
                System.out.println("NO");

        }
    }
}
