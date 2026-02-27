import java.util.TreeSet;

public class IntSet {
    private TreeSet<Integer> set = new TreeSet<>();
    public IntSet(int[] s){
        for(int x : s)
            this.set.add(x);
    }
    public TreeSet<Integer> getSet() {
        return set;
    }

    public IntSet intersection(IntSet o){
        TreeSet<Integer> tmp = new TreeSet<>();
        int[] a = new int[this.set.size()];
        int i = 0;
        for(int x : this.set){
            for(int y : o.getSet())
                if(x == y)
                    a[i++] = x;
        }
        return new IntSet(a);
    }
    public String toString(){
        String ans = "";
        for(int x : this.set)
            ans += String.format("%d ", x);
        return ans;
    }

}
