import java.util.*;
public class BienSoDep {
    public static boolean check1(String s){
        for(int i = 1; i < s.length(); i++){
            int a = s.charAt(i);
            int b = s.charAt(i - 1);
            if(a <= b)
                return false;
        }
        return true;
    }
    public static boolean check2(String s){
        for(int i = 1; i < s.length(); i++){
            if(s.charAt(i) != s.charAt(i - 1))
                return false;
        }
        return true;
    }
    public static boolean check3(String s){
        for(int i = 1; i < 3; i++){
            if(s.charAt(i) != s.charAt(i - 1))
                return false;
        }
        for(int i = 4; i < 5; i++){
            if(s.charAt(i) != s.charAt(i - 1))
                return false;
        }
        return true;
    }
    public static boolean check4(String s){
        for(int i = 0; i < 5; i++){
            if(s.charAt(i) != '6' && s.charAt(i) != '8')
                return false;
        }
        return true;
    }
    public static boolean check(String s){
        String s3 = s.substring(5, 8);
        String s2 = s.substring(9);
        String a = s3 + s2;
//        System.out.println(a);
        return check1(a) || check2(a) || check3(a) || check4(a);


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
