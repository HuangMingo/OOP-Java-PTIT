import java.util.*;
public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), n = sc.nextInt();
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        for(int i = 0; i < m; i++){
            int x = sc.nextInt();
            if(!a.contains(x))
                a.add(x);
        }
        for(int i = 0; i < n; i++){
            int x = sc.nextInt();
            if(!b.contains(x))
                b.add(x);
        }
        Collections.sort(a);
        Collections.sort(b);
        for(int it : a){
            if(b.contains(it))
                System.out.printf("%d ", it);
        }
        System.out.println();
        for(int it : a){
            if(!b.contains(it))
                System.out.printf("%d ", it);
        }
        System.out.println();
        for(int it : b){
            if(!a.contains(it))
                System.out.printf("%d ", it);
        }
//        System.out.println(b);
//        System.out.println(a);
    }
}
