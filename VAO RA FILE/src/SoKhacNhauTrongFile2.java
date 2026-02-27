import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class SoKhacNhauTrongFile2 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        DataInputStream in = new DataInputStream(new FileInputStream("DATA.IN"));
        int[] f = new int[1005];
        for(int i = 1; i <= 100000; i++){
            f[in.readInt()]++;
        }
        for(int i = 0; i <= 1000; i++)
            if(f[i] != 0)
                System.out.println(i + " " + f[i]);
    }
}
