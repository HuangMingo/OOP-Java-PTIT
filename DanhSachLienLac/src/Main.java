import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> li = new ArrayList<>();
        while(true){
            SinhVien u = new SinhVien();
            u.setThongtin(sc.nextLine(), sc.nextLine(),sc.nextLine(), sc.nextLine(), u.chuanHoasdt(sc.nextLine()));
            li.add(u);
        }

    }
}