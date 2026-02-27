import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class BaiTap1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MATRIX.in"));
        int t = sc.nextInt();
        while(t -- > 0){
            int n = sc.nextInt(), m = sc.nextInt(), k = sc.nextInt();
            ArrayList<Integer> set = new ArrayList<>();
            int a[][] = new int[n + 1][m + 1];
            for(int i = 1; i <= n; i++){
                for(int j = 1; j <= m; j++){
                    a[i][j] = sc.nextInt();
                    if(j == k){
                        set.add(a[i][j]);
                    }
                }
            }
            Collections.sort(set, new Comparator<Integer>() {
                @Override
                public int compare(Integer o1, Integer o2) {
                    return Integer.compare(o1, o2);
                }
            });
            int cnt = 0;
            for(int i = 1; i <= n; i++){
                for(int j = 1; j <= m; j++){
                    if(j == k)
                        System.out.printf("%d ", set.get(cnt++));
                    else
                        System.out.printf("%d ", a[i][j]);
                }
                System.out.println();
            }
        }
    }
}
