import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinhVien sv = new SinhVien();
        sv.setThongTin(sc.nextLine(), sc.nextLine(), sv.chuanHoaNs(sc.nextLine()), sc.nextDouble());
        sv.print();

    }
}