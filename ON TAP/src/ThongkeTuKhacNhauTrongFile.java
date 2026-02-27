import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class ThongkeTuKhacNhauTrongFile {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        int t = Integer.parseInt(sc.nextLine());
        TreeMap<String, Integer> m = new TreeMap<>();
        while(sc.hasNextLine()){
            String s = sc.nextLine();
            if(s.length() == 0) continue;
            for(String x : s.toLowerCase().trim().split("[^a-z0-9]")){
                if(x.length() != 0)
                    m.put(x, m.getOrDefault(x, 0) + 1);
            }
        }
        ArrayList<Map.Entry<String, Integer>> a = new ArrayList<>(m.entrySet());
        a.sort(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                if(o1.getValue() != o2.getValue())
                    return Integer.compare(o2.getValue(), o1.getValue());
                else
                    return o1.getKey().compareTo(o2.getKey());
            }
        });
        for(Map.Entry<String, Integer> x : a){
            System.out.println(x.getKey() + " " + x.getValue());
        }
        sc.close();
    }
}
