import java.util.Scanner;
import java.util.TreeSet;

public class HopCuaHaiDaySo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        TreeSet<Integer> s = new TreeSet<>();
        while(n > 0){
            int x;
            x = sc.nextInt();
            s.add(x);
            n--;
        }
        while(m > 0){
            int x;
            x = sc.nextInt();
            s.add(x);
            m--;
        }
        for(int x: s)
            System.out.print(x + " ");

    }

}