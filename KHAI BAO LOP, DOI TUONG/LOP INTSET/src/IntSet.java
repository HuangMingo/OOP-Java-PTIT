
import java.util.TreeSet;

public class IntSet {
    private int[] a;
    public IntSet(int[] a){
        this.a = a;
    }

    public int[] getA() {
        return a;
    }

    public IntSet union(IntSet o){
        TreeSet<Integer> s  = new TreeSet<>();
        for(int x : this.a)
            s.add(x);
        for(int x : o.getA())
            s.add(x);
        int[] ans = new int[s.size()];
        int i = 0;
        for(int x : s)
            ans[i++] = x;
        return new IntSet(ans);
    }
    public String toString(){
        String ans = "";
        for(int x : a)
            ans += String.format("%d ", x);
        return ans;
    }
}
