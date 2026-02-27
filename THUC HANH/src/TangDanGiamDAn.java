import java.util.*;
public class TangDanGiamDAn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            TreeSet<Integer> even = new TreeSet<>();
            TreeSet<Integer> odd = new TreeSet<>(Collections.reverseOrder());
            while(n-- > 0){
                int x = sc.nextInt();
                if(x % 2 == 0){
                    even.add(x);
                }
                else
                    odd.add(x);
            }
            for(Integer num : even){
                System.out.printf("%d ", num);

            }
            System.out.println();
            for(int num : odd)
                System.out.printf("%d ", num);
            System.out.println();
        }
    }
}
