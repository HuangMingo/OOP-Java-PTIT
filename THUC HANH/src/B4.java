import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.TreeSet;

public class B4 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream scin = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream scin2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<String> ds = (ArrayList<String>) scin.readObject();
        ArrayList<String> ds2 = (ArrayList<String>) scin2.readObject();
        TreeSet<String> set = new TreeSet<>();
        for(String s : ds){
            Scanner in = new Scanner(s);
            while(in.hasNext()){
                for(String x : ds2){
                    Scanner in2 = new Scanner(x);
                    String tmp = in.nextLine() + in2.nextLine();
                    set.add(tmp);
                }
            }
        }
        for(String x : set)
            System.out.println(x);
    }
}
