import java.util.Scanner;
public class GcdLcm {
    public static long gcd(long a, long b){
        while(b != 0){
            long c = a % b;
            a = b;
            b = c;
        }
        return a;
    }
    public static long lcm(long a, long b){
        return a * b / gcd(a, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long t = sc.nextInt();
        while(t > 0){
            long a = sc.nextInt(), b = sc.nextInt();
            System.out.print(lcm(a, b) + " " + gcd(a, b) + "\n");
            t--;
        }
    }

}
