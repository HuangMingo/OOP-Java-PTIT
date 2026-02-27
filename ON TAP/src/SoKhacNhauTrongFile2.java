import java.io.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class SoKhacNhauTrongFile2
{
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(new FileInputStream("DATA.IN"));
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int i = 1; i <= 100000; i++){
            int x = in.readInt();
            map.put(x, map.getOrDefault(x, 0) + 1);
        }
        for(Map.Entry x : map.entrySet()){
            System.out.println(x.getKey() + " " + x.getValue());
        }
    }
}
