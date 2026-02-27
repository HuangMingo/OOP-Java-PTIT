
import java.util.TreeSet;

public class WordSet {
    private String[] a;
    public WordSet(String s){
        String[] tmp = s.split(" ");
        String[] a = new String[tmp.length];
        int i = 0;
        for(String x : tmp)
            a[i++] = x.toLowerCase();
        this.a = a;
    }

    public String[] getA() {
        return a;
    }

    public String intersection(WordSet o){
        String ans = "";
        TreeSet<String> set = new TreeSet<>();
        for(String x : a)
            for(String y : o.getA())
                if(x.equals(y))
                    set.add(x);
        for(String x : set)
            ans += x  + " ";
        return ans;
    }
    public String union(WordSet o){
        TreeSet<String> s = new TreeSet<>();
        for(String x : a)
            s.add(x);
        for(String x : o.getA())
            s.add(x);
        String ans = "";
        for(String x : s)
            ans += x + " ";
        return ans;
    }
}
