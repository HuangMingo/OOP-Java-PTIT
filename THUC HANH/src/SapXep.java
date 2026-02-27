import java.util.*;

public class SapXep {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();

            ArrayList<Integer> a = new ArrayList<>();
            TreeMap<Integer, Integer> map = new TreeMap();
            HashMap<Integer, Integer> cnt = new HashMap();
            for(int i  = 0; i < n; i++){
                int x = sc.nextInt();
                a.add(x);
                cnt.put(x, cnt.getOrDefault(x, 0) + 1);
                map.put(x, i);
            }
            Collections.sort(a, new Comparator<Integer>() {
                @Override
                public int compare(Integer o1, Integer o2) {
                    if(cnt.get(o1) != cnt.get(o2))
                        return Integer.compare(cnt.get(o2), cnt.get(o1));
                    return Integer.compare(map.get(o1), map.get(o2));
                }
            });
            for(int x : a)
                System.out.printf("%d ", x);
            System.out.println();
        }
    }
}
