import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("LUYENTAP.in"));
        int t = sc.nextInt();
        ArrayList<ThiSinh> li = new ArrayList<>();
        while(t -- > 0){
            sc.nextLine();
            String name = sc.nextLine();
            try{
                int soLamDung = Integer.parseInt(sc.next()), submit = Integer.parseInt(sc.next());
                li.add(new ThiSinh(name, soLamDung, submit));
            } catch (NumberFormatException e) {
            }

        }
        li.sort(ThiSinh::compareTo);
        for(ThiSinh it: li){
            it.print();
        }
    }
}
