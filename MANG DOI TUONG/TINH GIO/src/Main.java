import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<GameThu> a = new ArrayList<>();
        while(t -- > 0){
            a.add(new GameThu(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        Collections.sort(a, new Comparator<GameThu>() {
            @Override
            public int compare(GameThu o1, GameThu o2) {

                return Integer.compare(o2.phutChoi(), o1.phutChoi());

            }
        });
        for(GameThu it : a)
            System.out.println(it);
    }
}
