import java.util.Scanner;

public class HinhChuNhat {
    public static void main(String[] args) {
        int a, b;
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        b = sc.nextInt();
        if(a <= 0 || b <= 0)
            System.out.print(0);
        else
            System.out.println((a + b) * 2 + " " + a * b);
    }
}
