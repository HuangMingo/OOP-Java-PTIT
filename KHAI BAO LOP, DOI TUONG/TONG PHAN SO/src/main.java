import java.util.*;
public class main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            PhanSo a  = new PhanSo(sc.nextLong(), sc.nextLong());
            PhanSo b = new PhanSo(sc.nextLong(), sc.nextLong());
            PhanSo c = a.add(b);
            System.out.printf("%d/%d\n", c.getTu(), c.getMau());
        }
    }


