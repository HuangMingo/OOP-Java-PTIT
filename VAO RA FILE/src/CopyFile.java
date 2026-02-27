import java.io.*;
import java.util.*;
public class CopyFile {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner in = new Scanner(new File("A.in"));
        PrintWriter out = new PrintWriter(new File("B.in"));
        while(in.hasNext()){
            out.println(in.nextLine());
        }
        out.close();
    }
}
