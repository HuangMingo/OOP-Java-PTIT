import java.util.*;

public class LietKeVaDem {
    public static boolean check(String n){
        for(int i = 0; i < n.length() - 1; i++){
            if(n.charAt(i + 1) < n.charAt(i))
                return false;
        }
        return true;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, Integer> m = new LinkedHashMap<>();
//        for(int i = 1; i <= 10000; i++){
//            String s = sc.next();
//            m.put(s, m.getOrDefault(s, 0) + 1);
//        }
        while(sc.hasNext()){
            String s = sc.next();
            if(check(s))
            m.put(s, m.getOrDefault(s, 0) + 1);
        }
        ArrayList<Map.Entry<String, Integer>> a = new ArrayList<>();
        for(Map.Entry<String, Integer> x : m.entrySet()){
            a.add(x);
        }
        a.sort(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                    return o2.getValue().compareTo(o1.getValue());
            }
        });
        for(Map.Entry<String, Integer> x  :a){
            System.out.println(x.getKey() + " " + x.getValue());
        }

    }
}