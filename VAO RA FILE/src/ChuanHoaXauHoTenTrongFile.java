import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ChuanHoaXauHoTenTrongFile {
    public static String chuanHoa(String s){
        s = s.trim();
        String[] p = s.split("\\s+");
        String ans = "";
        for(String it : p){
            ans += it.substring(0, 1).toUpperCase() + it.substring(1).toLowerCase();
            ans += " ";
        }
        return ans;
    }
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        while(sc.hasNext() && true){
            String s = sc.nextLine();
            if(s.compareTo("END") == 0)
                break;
            System.out.println(chuanHoa(s));
        }
    }
}
