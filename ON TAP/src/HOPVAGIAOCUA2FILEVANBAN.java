import java.io.File;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

public class HOPVAGIAOCUA2FILEVANBAN {
    public static class WordSet{
        private TreeSet<String> ts;
        public WordSet(String x) throws FileNotFoundException {
            Scanner sc = new Scanner(new File(x));
            TreeSet<String >ts = new TreeSet<>();
            while(sc.hasNext()){
                String s = sc.next();
                ts.add(s);
            }
            this.ts = ts;
        }

        public TreeSet<String> getTs() {
            return ts;
        }
        public String union(WordSet o){
            TreeSet<String> hop = new TreeSet<>();
            for(String x : this.ts){
                hop.add(x.toLowerCase());
            }
            for(String x : o.getTs()){
                hop.add(x.toLowerCase());
            }
            String ans = "";
            for(String s : hop)
                ans += s + " ";
            return ans.trim();
        }
        public String intersection(WordSet o){
            TreeSet<String> giao = new TreeSet<>(), hop = new TreeSet<>();
            for(String x : this.ts){
                hop.add(x.toLowerCase());
            }
            for(String x : o.getTs()){
                if(hop.contains(x.toLowerCase()))
                    giao.add(x.toLowerCase());
            }
            String ans = "";
            for(String s : giao)
                ans += s + " ";
            return ans.trim();
        }
    }
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
