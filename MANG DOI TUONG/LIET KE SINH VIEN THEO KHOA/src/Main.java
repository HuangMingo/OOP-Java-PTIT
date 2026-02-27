import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<SinhVien> a = new ArrayList<>();
        while(t-- > 0){
            String id = sc.nextLine(),
                    name = sc.nextLine(),
                    lop = sc.nextLine(),
                    email = sc.nextLine();
            a.add(new SinhVien(id, name, lop, email));
        }
        int c = sc.nextInt();
        sc.nextLine();
        while(c-- > 0){
            String s = sc.nextLine();
            System.out.println("DANH SACH SINH VIEN KHOA " + s + ":");
            s = s.substring(2);
//            System.out.println(s);
            for(SinhVien x : a){
                if(x.getKhoa().equals(s))
                    System.out.println(x);
//                System.out.println(x.getKhoa());
            }
        }
    }
}