import java.util.Scanner;

public class J02013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        int i = 1;
        while(true) {

            boolean check = false;
            for (int j = 0; j < n - 1; j++) {
                if(a[j + 1] < a[j]){
                    int tmp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = tmp;
                    check = true;
                }
            }
            if(!check)
                break;
            System.out.printf("Buoc %d: ", i++);
            for (int j = 0; j < n; j++) {
                System.out.printf("%d ", a[j]);;
            }
            System.out.println();

        }

    }
}
