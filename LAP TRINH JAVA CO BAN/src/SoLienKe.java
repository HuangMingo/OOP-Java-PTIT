import java.util.Scanner;
public class SoLienKe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            String s = sc.next();
            String check = "YES\n";
            for(int i = 0; i < s.length() - 1; i++){
                if(Math.abs(s.charAt(i + 1) - s.charAt(i)) != 1){
                    check = "NO\n";
                    break;
                }

            }
            System.out.println(check);
            t--;
        }
    }
}
