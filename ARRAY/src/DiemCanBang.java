import java.util.*;
public class DiemCanBang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            int n = sc.nextInt();
            int[] a = new int[n + 2];
            int[] ps = new int[n + 2];
            for(int i = 1; i <= n; i++){
                a[i] = sc.nextInt();
            }
            for(int i = 1; i <= n; i++){
                ps[i] = ps[i - 1] + a[i];
            }
            int check = -1;
            for(int i = 1; i <= n; i++){
                if(ps[n] - ps[i] == ps[i - 1]){
                    check = i;
                    break;
                }

            }
            System.out.println(check);
            t--;
        }
    }
}
