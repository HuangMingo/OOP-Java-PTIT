import java.util.Scanner;

public class J02023 {
    public static String solonnhat(int n, int s){
        String ans = "";
        int x = 9;
        while(s != 0 && x != -1){
//            System.out.println(ans);
            if(s / x <= n && s / x != 0){
                int m = s / x;
                while(m-- > 0) {
                    ans += String.format("%d", x);
                    s -= x;
                }

            }
            else x--;
        }
        if(!ans.equals(""))
            return ans;
        return "-1";
    }
//    public static String sonhonhat(int n, int s){
//
//    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), s = sc.nextInt();
        System.out.println(solonnhat(n, s));
    }
}
