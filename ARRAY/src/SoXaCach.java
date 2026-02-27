import java.util.*;
public class SoXaCach{
    public static boolean check(ArrayList<Integer> a, int n){
        for(int i = 0; i < n - 1; i++){
            if(Math.abs(a.get(i) - a.get(i + 1)) == 1)
                return false;
        }
        return true;
    }
    public static void print(ArrayList<Integer> a, int n){
        for(int i = 0; i < n; i++)
            System.out.printf("%d", a.get(i));
        System.out.println();
    }
    public static void permutation(ArrayList<Integer> a, int n){
        while(true){
//            System.out.println(1);
            if(check(a, n))
                print(a, n);
            int i = n - 2;
            while(i >= 0 && a.get(i) > a.get(i + 1))
                i --;
            if(i == -1)
                break;
            int k = n - 1;
            while(k >= 0 && a.get(k) < a.get(i))
                k--;
            Collections.swap(a, i, k);
            Collections.reverse(a.subList(i + 1, n));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            ArrayList<Integer> a = new ArrayList<>();
            for(int i = 0; i < n; i++)
                a.add(i + 1);
            permutation(a, n);
        }
    }
}