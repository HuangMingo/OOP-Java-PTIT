import java.util.Arrays;
import java.util.Scanner;
public class PhanTichThuaSoNguyenTo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 1; tc <= t; tc++){
            int n = sc.nextInt();
            int i = 2;
            System.out.print("Test " + tc + ": ");
            while(i * i <= n){
                if (n % i == 0) {
                    int mu = 0;
                    while(n % i == 0) {
                        mu++;
                        n /= i;
                    }
                   System.out.print(i + "(" + mu + ")" + " ");
                }
                i++;
            }
            if(n != 1)
                System.out.print(n + "(" + 1 + ")");
            System.out.print("\n");
        }
    }
}
