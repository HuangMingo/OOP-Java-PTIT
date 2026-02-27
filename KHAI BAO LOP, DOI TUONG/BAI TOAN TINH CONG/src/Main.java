import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int lcb = sc.nextInt(), snc = sc.nextInt();
        sc.nextLine();
        String chucVu = sc.nextLine();
        NhanVien n = new NhanVien(name, lcb, snc, chucVu);
        n.print();
    }
}
