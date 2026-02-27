import java.util.Scanner;
//imprt M
public class SoNguyenTo {
    public static int snt(int n){
        if(n <= 1)
            return 0;
        if(n <= 3)
            return 1;
        if(n % 2 == 0 || n % 3 == 0)
            return 0;
        for(int i = 5; i <= Math.sqrt(n); i += 6){
            if(n % i == 0 || n % (i + 2) == 0)
                return 0;
        }
        return 1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            int n = sc.nextInt();
            if(snt(n) == 1)
                System.out.println("YES");
            else
                System.out.println("NO");
            t--;
        }
    }
}
