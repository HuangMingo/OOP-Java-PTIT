package J04017;

import java.util.Arrays;
import java.util.Scanner;

public class Matrix {
    private int n, m;
    private int[][] a;
    public Matrix(int n, int m) {
        this.n = n;
        this.m = m;
        this.a = new int[n][m];
    }
    public void nextMatrix(Scanner sc){
        for(int i = 0; i < this.n; i++){
            for(int j = 0; j < this.m ;j++){
                this.a[i][j] = sc.nextInt();
            }
        }
    }
    public Matrix trans(){
        Matrix b = new Matrix(this.m, this.n);
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                b.a[j][i] = this.a[i][j];
            }
        }
        return b;
    }
    public Matrix mul(Matrix o){
        Matrix c = new Matrix(n, n);
        for(int i = 0; i < n; i++){
            for(int k = 0; k < m ;k++){
                for(int j = 0; j < n; j++){
                    c.a[i][j] += this.a[i][k] * o.a[k][j];
                }
            }
        }
        return c;
    }

    @Override
    public String toString() {
        String ans = "";
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                ans += String.format("%d ", a[i][j]);
            }
            ans += "\n";
        }
        return ans;
    }
}
