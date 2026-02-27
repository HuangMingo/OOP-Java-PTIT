import java.io.*;
import java.util.*;
public class CopyFileNhiPhan {
    public static void main(String[] args) throws IOException {
       FileInputStream in = new FileInputStream(new File("A.docx"));
       FileOutputStream out = new FileOutputStream(new File("B.docx"));
       while(true){
           int t = in.read();
           if(t == -1)
               break;
           out.write(t);
       }

       out.close();
    }
}
