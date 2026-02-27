import java.util.*;

public class B1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            HashMap<Integer, Integer> m = new HashMap<>();
            HashMap<Integer, Integer> f = new HashMap<>();
            int n = sc.nextInt();
            ArrayList<Integer> list = new ArrayList<>();
            for(int i = 0; i < n; i++){
                int x = sc.nextInt();
                list.add(x);
                m.put(x, m.getOrDefault(x, 0) + 1);
                f.putIfAbsent(x, i);
            }
            Collections.sort(list, new Comparator<Integer>() {
                @Override
                public int compare(Integer o1, Integer o2) {
                    if (m.get(o1) != m.get(o2))
                        return m.get(o2) - m.get(o1);
                    return f.get(o1) - f.get(o2);
                }
            });
            for(int x : list)
                System.out.printf("%d ", x);
            System.out.println();
        }

    }
}
