import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
public class THONGKETUKHACNHAUTRONGFILENHIPHAN {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<String> a = (ArrayList<String>) in.readObject();
        TreeMap<String, Integer> m = new TreeMap<>();
        for(String x : a){
            for(String sen : x.toLowerCase().trim().split("[^a-z0-9]")){
                if(!sen.equals(""))
                    m.put(sen, m.getOrDefault(sen, 0) + 1);
            }
        }
        ArrayList<Map.Entry<String, Integer>> cnt = new ArrayList<>(m.entrySet());
        cnt.sort(new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                if(o1.getValue() != o2.getValue())
                    return Integer.compare(o2.getValue(), (o1.getValue()));
                return o1.getKey().compareTo(o2.getKey());
            }
        });
        for(Map.Entry<String, Integer> x : cnt){
            System.out.println(x.getKey() + " " + x.getValue());
        }
        in.close();
    }
}
