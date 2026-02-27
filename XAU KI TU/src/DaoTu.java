import java.util.*;
public class DaoTu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            String[] word = s.split("\\s+");
            for (String str : word) {
                String a = "";
                for(int i = 0; i < str.length(); i++)
                    a = str.charAt(i) + a;
                System.out.printf("%s ", a);
            }
            System.out.println();
        }
    }
}
