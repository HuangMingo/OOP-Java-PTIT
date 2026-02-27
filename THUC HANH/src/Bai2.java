import java.util.*;

public class Bai2 {
    public static void chuanhoa1(String s){
        s = s.toLowerCase();
        s = s.trim();
        String[] word = s.split("\\s+");
        int n = word.length;
        String t = word[n - 1].substring(0, 1);
        t = t.toUpperCase();
        System.out.printf("%s", t);
        System.out.printf("%s ", word[n- 1].substring(1));
        for(int i = 0; i < n - 1; i ++){
            String x = word[i].substring(0, 1);
            x = x.toUpperCase();
            System.out.printf("%s", x);
            System.out.printf("%s ", word[i].substring(1));
        }
    }
    public static void chuanhoa2(String s){
        s = s.toLowerCase();
        s.trim();
        String[] word = s.split("\\s+");
        int n = word.length;

        for(int i = 1; i < n; i ++){
            String x = word[i].substring(0, 1);
            x = x.toUpperCase();
            System.out.printf("%s", x);
            System.out.printf("%s ", word[i].substring(1));
        }
        String t = word[0].substring(0, 1);
        t = t.toUpperCase();
        System.out.printf("%s", t);
        System.out.printf("%s ", word[0].substring(1));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int q =  sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            if(q == 1){
                chuanhoa1(s);
            }
            else
                chuanhoa2(s);
            System.out.println();
        }
    }
}
