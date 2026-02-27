import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TIMVITRIXAUCON {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("STRING.in"));
        sc.nextLine();
        while(sc.hasNextLine()){
            String s1 = sc.nextLine(), s2 = sc.nextLine();
            int n = s1.length(), m = s2.length();
            s1 = " " + s1;
            s2 = " " + s2;
            int i = 1;
            while(i + m - 1<= n){
               if(s1.substring(i, i + m).compareTo(s2.substring(1)) == 0){
                   System.out.printf("%d ", i);
               }
//                System.out.println(s1.substring(i, i + m));
               i += 1;
            }
            System.out.println();
        }
    }
}
