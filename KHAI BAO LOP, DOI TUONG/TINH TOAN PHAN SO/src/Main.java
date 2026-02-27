import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt(), d = sc.nextInt();
            PhanSo A = new PhanSo(a, b);
            PhanSo B = new PhanSo(c, d);
            PhanSo C = A.powOfSum(B);
            PhanSo D = A.multiply(B, C);
            C.print();
            D.print();
            System.out.println();
        }
    }
}
