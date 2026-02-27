import java.util.Scanner;
public class SapXepNoiBot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++)
            a[i] = sc.nextInt();
        int t = 1;
        while(true){

            int i = 0;
            while(a[i + 1] < a[i]){
               int tmp = a[i];
               a[i] = a[i + 1];
                a[i + 1] = tmp;
               i++;
            }
            if(i == 0) break;
            System.out.print("Buoc " + t + ": ");
            for(int j = 0; j < n; j++)
                System.out.print(a[j] + " ");
            System.out.println();

            t++;
        }
    }
}
