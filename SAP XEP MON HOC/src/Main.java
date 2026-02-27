import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONHOC.in"));
        ArrayList<MonHoc> li = new ArrayList<>();
        HashSet<String> check = new HashSet<>();
//        int t = sc.nextInt();
        sc.nextLine();
        while(sc.hasNextLine()){
            String id = sc.nextLine();
            String name = sc.nextLine();
            String hinhThuc = sc.nextLine();
            if(!check.contains(id)){
                li.add(new MonHoc(id, name, hinhThuc));
                check.add(id);
            }
        }
        li.sort(MonHoc::compareTo);
        for(MonHoc it : li)
            it.print();
    }
}
