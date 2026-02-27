import java.util.*;

public class CatDoi {
    public String answer(String s){
        String ans = "";
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            if(c == '0')
                ans += "0";
            else if(c == '1')
                ans += "1";
            else if(c == '8')
                ans += "0";
            else if(c == '9')
                ans += "0";
            else{
                return "INVALID";
            }
        }
        int i = 0;
        if(ans.length() > 1 && ans.charAt(0) == '0'){
            while(!ans.isEmpty() && ans.charAt(0) == '0')
                ans = ans.substring(1);
            if(ans.equals(""))
                return "INVALID";
        }
        return ans;
    }
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int t = sc.nextInt();
     sc.nextLine();
     while(t-- > 0){
         String s = sc.nextLine();
         CatDoi cd = new CatDoi();
         System.out.println(cd.answer(s));
     }
    }
}
