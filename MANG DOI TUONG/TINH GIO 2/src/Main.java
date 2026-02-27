import java.text.ParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<GameThu> a = new ArrayList<>();
        while(t-- > 0){
            String id = sc.nextLine();
            String name = sc.nextLine();
            String gioVao = sc.nextLine();
            String gioRa = sc.nextLine();
            a.add(new GameThu(id, name, gioVao, gioRa));
        }
        a.sort(new Comparator<GameThu>() {
            @Override
            public int compare(GameThu o1, GameThu o2) {
                return Long.compare(o2.getThoiGianChoi(), o1.getThoiGianChoi());
            }
        });
        for(GameThu x : a)
            System.out.println(x);
    }
}
