import java.util.Scanner;
public class TinhSoFibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            int n = sc.nextInt();
            if(n == 1 || n == 2)
                System.out.println(1);
            else{
                long a = 1, b = 1, c = 0;
                for(int i = 3; i <= n; i++){
                    c = a + b;
                    a = b;
                    b = c;
                }
                System.out.println(c);
            }
        }
        t--;
    }

}
