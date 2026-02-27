import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class LoaiBoSoNguyen {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        ArrayList<String> a = new ArrayList<>();
        while(sc.hasNext()){
            String tmp = sc.next();
            try{
                int x = Integer.parseInt(tmp);
            }
            catch(NumberFormatException nfe){
                a.add(tmp);
            }
        }
        Collections.sort(a);
        for(String s : a)
            System.out.printf("%s ", s);
    }
}
