import java.util.*;
public class J01010 {
    public static String change(String s){
        String x = "";
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '0')
                x += "0";
            else if(c == '1')
                x += "1";
            else if(c == '8')
                x += "0";
            else if(c == '9')
                x += '0';
            else return "INVALID";

        }
        return x;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t -- > 0){
            String s = sc.next();
            s = change(s);
            if(s != "INVALID") {
                int n = Integer.parseInt(s);
                if(n == 0)
                    System.out.println("INVALID");
                else
                    System.out.println(n);
            }
            else
                System.out.println(s);
        }
    }
}
