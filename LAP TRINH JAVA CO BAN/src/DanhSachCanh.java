import java.util.*;

public class DanhSachCanh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
//        Vector<Integer> v = new Vector<>();
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n ;j++){
                int x;
                x = sc.nextInt();
                if(x == 1 && i < j)
                    System.out.printf("(%d,%d)\n", i, j);
            }
        }
    }
}
