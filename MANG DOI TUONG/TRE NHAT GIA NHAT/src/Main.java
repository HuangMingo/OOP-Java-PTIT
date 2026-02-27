import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<Nguoi> a = new ArrayList<>();
        while(t-- > 0){
            a.add(new Nguoi(sc.next(), sc.next()));
        }
        Collections.sort(a, new Comparator<Nguoi>() {
            @Override
            public int compare(Nguoi o1, Nguoi o2) {
                return o1.dao().compareTo(o2.dao());
            }
        });

        System.out.println(a.get(a.size() - 1).getName());
        System.out.println(a.get(0).getName());
    }
}
