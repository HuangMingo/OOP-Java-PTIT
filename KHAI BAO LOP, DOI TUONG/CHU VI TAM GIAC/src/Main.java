import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            Diem A = new Diem(sc.nextDouble(), sc.nextDouble());
            Diem B = new Diem(sc.nextDouble(), sc.nextDouble());
            Diem C = new Diem(sc.nextDouble(), sc.nextDouble());
            double AB = A.distance(B), AC = A.distance(C), BC = B.distance(C);
            if(AB + AC > BC && AB + BC > AC && AC + BC > AB)
                System.out.printf("%.3f\n", AB + AC + BC);

            else System.out.println("INVALID\n");
        }
    }
}
