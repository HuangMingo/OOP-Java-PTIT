import java.util.*;

public class SoNguyenThuy {
    public static String reverse(String s){
        String ans = "";
        for(int i = 0; i < s.length(); i++){
            ans = s.charAt(i) + ans;
        }
        return ans;
    }
    public static boolean check(String s){
        if(s == reverse(s))
            return true;
        else
            return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            Queue<String> q = new LinkedList<>();
            q.add("44");
            q.add("55");
            while(!q.isEmpty()){
                String s = q.peek();
                q.remove();

                    System.out.printf("%s ", s);
                    n--;

                q.add(s + reverse(s));
//                q.add(s + "5");
                if(n == 0)
                    break;
            }
            System.out.println();
        }
    }
}
