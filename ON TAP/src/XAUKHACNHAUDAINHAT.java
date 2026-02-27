import java.util.Scanner;

public class XAUKHACNHAUDAINHAT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t -- > 0){
            String a = sc.nextLine(), b = sc.nextLine();
            String ans = "";
            if(!a.equals(b))
                System.out.println(Math.max(a.length(), b.length()));
            else{
                System.out.println(-1);
            }
        }

    }
}
