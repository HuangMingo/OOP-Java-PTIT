

import java.util.*;

public class J03022 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "";
        while (sc.hasNextLine()){
            String line = sc.nextLine();
            s += " " + line;
        }
        s = s.replace("?", ".");
        s = s.replace("!", ".");
        String[] a = s.split("\\.");
        for (String x : a){
            x = x.trim();
            x = x.substring(0, 1).toUpperCase() + x.substring(1).toLowerCase();
            String[] tmp = x.split("\\s+");
            for (String y : tmp){
                System.out.print(y + " ");
            }
            System.out.println();
        }
    }
}