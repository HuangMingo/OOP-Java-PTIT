import java.util.*;

public class WordSet {
    private TreeSet<String> set;

    public WordSet(String s){
        s = s.trim();
        String p[] = s.split(" ");
        TreeSet<String> ans = new TreeSet<>();
        for(String x : p)
            ans.add(x.toLowerCase());
        this.set = ans;
    }
    public WordSet union(WordSet s){
        WordSet uni = new WordSet("");
        uni.set.addAll(s.set);
        uni.set.addAll(this.set);
        return uni;
    }
    public WordSet intersection(WordSet s){
        WordSet inter = new WordSet("");
        inter.set.addAll(this.set);
        inter.set.retainAll(s.set);
        return inter;
    }
    public String toString(){
        String ans = "";
        for(String it : this.set){
            ans += it + " ";
        }
        return ans;
    }
}
