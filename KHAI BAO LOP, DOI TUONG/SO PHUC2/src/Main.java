import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int x = sc.nextInt(), y = sc.nextInt(), z = sc.nextInt(), k = sc.nextInt();
            SoPhuc s = new SoPhuc(x, y);
            SoPhuc s2 = new SoPhuc(z, k);
            System.out.println(s.c(s2) + ", " + s.d(s2));
        }
    }
}
