import java.util.*;
public class ChiaHetCho11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            long sum = 0;
            for(int i = 0; i < s.length(); i++){
                sum = sum * 10 + s.charAt(i) - '0';
                sum = sum % 11;
            }
            if(sum == 0)
                System.out.println("1");
            else
                System.out.println(0);
        }
    }
}
