import java.util.*;

public class GiaoCuaHaiDaySo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        Set<Integer> a = new TreeSet<>();
        Set<Integer> b = new TreeSet<>();
        while(n > 0){
            int x= sc.nextInt();
            a.add(x);
            n--;
        }
        while(m > 0){
            int x = sc.nextInt();
            b.add(x);
            m--;
        }
        a.retainAll(b);
        for(int x: a){
            System.out.print(x + " ");

        }
    }
}