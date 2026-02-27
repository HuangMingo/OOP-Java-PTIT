import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class J02009 {
    public static class Pair{
        private int a, b;

        public Pair(int a, int b) {
            this.a = a;
            this.b = b;
        }

        public int getA() {
            return a;
        }

        public int getB() {
            return b;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Pair> a = new ArrayList<>();
        for(int i = 0; i < n; i++){
            int x = sc.nextInt(), y = sc.nextInt();
            a.add(new Pair(x, y));
        }
        a.sort(new Comparator<Pair>() {
            @Override
            public int compare(Pair o1, Pair o2) {
                return Integer.compare(o1.getA(), o2.getA());
            }
        });
        int now = 0;
        for(Pair x : a){
            if(x.getA() >= now)
                now += x.getA() - now + x.getB();
            else now += x.getB();

        }
        System.out.println(now);



    }
}
