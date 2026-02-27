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
        int c = sc.nextInt();
        sc.nextLine();
        a.sort(new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                return 0;
            }
        })
        while(c-- > 0){
            String s = sc.nextLine();
            System.out.println("DANH SACH SINH VIEN LOP" + s +":");
            for(SinhVien x : a){
                if(x.getLop().compareTo(s) == 0)
                    System.out.println(x);
            }
        }
//        for(SinhVien x : a)
//            System.out.println(x);
    }
}
