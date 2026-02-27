import com.sun.source.tree.Tree;

import java.util.*;

public class SoLocPhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
           Queue<String> q = new LinkedList<>();
           TreeSet<String> set = new TreeSet<>();
           q.add("6");
           q.add("8");
           while(!q.isEmpty()){
               String s = q.peek();
               q.remove();
               if(s.length() > n)
                   break;
               set.add(s);
               q.add(s + "6");
               q.add(s + "8");
           }
            System.out.println(set.size());
           for(String s : set.reversed()){
               System.out.printf("%s ", s);
           }
            System.out.println();

        }
    }
}
