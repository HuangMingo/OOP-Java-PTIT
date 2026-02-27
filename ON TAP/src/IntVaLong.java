import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.Scanner;

public class IntVaLong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        if(t >=  Math.pow(2, 31) && t <= Math.pow(2, 63))
            System.out.println("Thoaman");
//        ObjectInputStream in = new ObjectInputStream(new FileInputStream(""));
//        DataInputStream in = new DataInputStream(new FileInputStream(""));
    }

}
