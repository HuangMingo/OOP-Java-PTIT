import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<SinhVien> a = new ArrayList<>();
        while(t-- > 0){
            String id = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();
            a.add(new SinhVien(id, name, lop, email));
        }
        a.sort(new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                if(o1.getLop().compareTo(o2.getLop()) != 0)
                    return o1.getLop().compareTo(o2.getLop());
                return o1.getId().compareTo(o2.getId());
            }
        });
        for(SinhVien x : a)
            System.out.println(x);
    }
}
