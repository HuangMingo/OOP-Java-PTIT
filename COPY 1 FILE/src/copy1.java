import java.io.*;

public class copy1 {
    public static void main(String[] args) throws IOException {
        FileInputStream in = new FileInputStream("HW1_Cauhoi.docx");
        FileOutputStream out = new FileOutputStream("B.docx");
        while(true){
            int x = in.read();
            if(x == -1) break;
            out.write(x);
        }
        in.close();
        out.close();
    }
}
