import java.util.Scanner;
public class MangDoiXung {
    public static boolean palindrome(int[] a, int n){
        int i = 0, m = n - 1;
        while(i < m){
            if(a[i] != a[m])
                return false;
            i++;
            m--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; i++) a[i] = sc.nextInt();
            if(palindrome(a, n))
                System.out.println("YES");
            else
                System.out.println("NO");
            t--;
        }
    }

}
