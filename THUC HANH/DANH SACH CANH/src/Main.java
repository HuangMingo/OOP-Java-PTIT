import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        ArrayList<Pair<Integer, Integer>> ds = new ArrayList<>();
        for(int i = 1; i <= v; i++){
            for(int j = 1; j <= v; j++){
                int x = sc.nextInt();
                if(j >= i && x == 1)
                    ds.add(new Pair(i, j));
            }
        }
        for(Pair<Integer, Integer> it : ds)
            System.out.println(it);
    }
}
