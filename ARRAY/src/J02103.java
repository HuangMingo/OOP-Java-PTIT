    import java.util.*;
    public class J02103 {
        public static long[][] multiplyMatrix(long[][] a, long[][] b, int n, int m){
            long[][] c = new long[n][n];
            for(int i = 0; i < n; i ++){
                for(int j = 0; j < n; j ++){
                    c[i][j] = 0L;
                    for(int k = 0; k < m; k ++){
                        c[i][j] += a[i][k] * b[k][j];
                    }
                }
            }
            return c;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int q = sc.nextInt();
            for(int t = 1; t <= q; t ++){
                int n = sc.nextInt(), m = sc.nextInt();
                long[][] a = new long[n][m], b = new long[m][n];
                for(int i = 0; i < n; i++){
                    for(int j = 0; j < m; j++){
                        a[i][j] = sc.nextLong();
                        b[j][i] = a[i][j];
                    }
                }
                System.out.printf("Test %d: \n", t);
                long[][] c = multiplyMatrix(a, b, n, m);
                for(int i = 0; i < n; i++){
                    for(int j = 0; j < n; j++)
                        System.out.printf("%d ", c[i][j]);
                    System.out.println();
            }
            }
        }
    }
