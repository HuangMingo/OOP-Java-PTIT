import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class SAPXEPMATRAN {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATRIX.in"));
        int q = sc.nextInt();
        while(q-- > 0){
            try{
                int n = Integer.parseInt(sc.next()), m = Integer.parseInt(sc.next()),
                        i = Integer.parseInt(sc.next());
                int[][] a = new int[n][m];
                ArrayList<Integer> t = new ArrayList<>();
                for(int j = 0; j < n; j++){
                    for(int k = 0; k < m; k++){
                        a[j][k] = Integer.parseInt(sc.next());
                    }
                }
                for(int k = 0; k < n; k++){
                    t.add(a[k][i-1]);
                }
                Collections.sort(t);
                int x = 0;
                for(int j= 0; j < n; j++){
                    a[j][i - 1] = t.get(x ++ );
                }
                for(int j = 0; j < n; j++){
                    for(int k = 0; k < m; k++){
                        System.out.printf("%d ", a[j][k]);
                    }
                    System.out.println();
                }
            } catch (NumberFormatException e) {
                throw new RuntimeException(e);
            }
        }
        sc.close();
    }
}