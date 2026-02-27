import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeSet;

public class FileNhiPhan {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream scin = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<String> ds = (ArrayList<String>) scin.readObject();
        TreeSet<Integer> set = new TreeSet<>();
        for(String s : ds){
            Scanner in = new Scanner(s);
            while(in.hasNext()){
                try{
                    String tmp = in.next();
                    int x = Integer.parseInt(tmp);
                    set.add(x);
                } catch (NumberFormatException e) {
                }
            }
        }
        for(int x : set)
            System.out.println(x);
    }
}
