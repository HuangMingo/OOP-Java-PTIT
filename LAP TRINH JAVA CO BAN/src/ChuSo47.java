import java.util.Scanner;
public class ChuSo47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(), s4 = 0, s7 = 0;
        while(n > 0){
            long a = n % 10;
            if(a == 4)
                s4++;
            else if(a == 7)
                s7 ++;
            n /= 10;
        }
        if(s4 + s7 == 4 || s4 + s7 == 7)
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}
