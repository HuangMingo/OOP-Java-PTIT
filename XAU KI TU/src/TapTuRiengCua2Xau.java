import java.util.*;
public class TapTuRiengCua2Xau {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t -- > 0){
            Set<String> se = new HashSet<>();
            String a = sc.nextLine();
            String b = sc.nextLine();
            String[] word = a .split("\\s+");
            for(String s: word)
                se.add(s);
            word = b.split("\\s+");
            for(String s: word)
                se.remove(s);
            for(String s : se)
                System.out.printf("%s ", s);
            System.out.println();
        }
    }
}
