import java.util.*;
import java.lang.*;
public class J01005 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt(), h = sc.nextInt();
            for(double i = 1; i <= n - 1; i ++){
                double d = i / n;
                System.out.printf("%f ", 1D * Math.sqrt(d) * h);
            }
            System.out.println();
        }
    }
}
