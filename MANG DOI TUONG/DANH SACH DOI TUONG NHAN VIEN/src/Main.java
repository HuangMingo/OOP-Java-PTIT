import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        List<NhanVien> l = new ArrayList<>();
        sc.nextLine();
        while(t-- > 0){
            l.add(new NhanVien(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        for(NhanVien it : l)
            System.out.println(it);
    }
}
