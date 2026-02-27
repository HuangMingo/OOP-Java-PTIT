import java.util.*;
public class LietKeToHop1 {
    static int[] a = new int[15];
    public static void Try(int n, int k){
        int cnt = 0;
        for(int i = 1; i <= k; i++) a[i] = i;
        while(true){
            for(int i = 1; i <= k; i++)
                System.out.printf("%d ", a[i]);
            System.out.println();
            cnt++;
            int i = k;
            while(i >= 1 && a[i] == n - k + i){
                    i--;
            }
            if(i == 0)
                break;
            a[i] ++;
            for(int j = i + 1; j <= k; j++)
                a[j] = a[j - 1] + 1;
        }
        System.out.printf("Tong cong co %d to hop", cnt);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), k = sc.nextInt();
        Try(n, k);
    }
}
