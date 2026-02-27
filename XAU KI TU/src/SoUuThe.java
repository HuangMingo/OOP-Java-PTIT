import java.util.*;
public class SoUuThe {
    public static String check(String s){
        int even = 0, odd = 0;
        for(int i = 0; i < s.length(); i++){
            if(Character.isLetter(s.charAt(i)))
                return "INVALID";
            int num = s.charAt(i) - '0';
            if(num % 2 == 0)
                even ++;
            else odd++;

        }
        if(even > odd && s.length() % 2 == 0)
            return "YES";
        else if(even < odd && s.length() % 2 != 0)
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
