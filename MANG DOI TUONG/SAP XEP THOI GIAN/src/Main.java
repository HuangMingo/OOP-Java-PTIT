import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        ArrayList<ThoiGian> a = new ArrayList<>();
        while(t-- > 0){
            a.add(new ThoiGian(sc.nextInt(), sc.nextInt(), sc.nextInt()));
        }
        Collections.sort(a, new Comparator<ThoiGian>() {
            @Override
            public int compare(ThoiGian o1, ThoiGian o2) {
                if(o1.getHour()!= o2.getHour())
                    return o1.getHour() - o2.getHour();
                if(o1.getMinute() != o2.getMinute())
                    return o1.getMinute() - o2.getMinute();
                return o1.getSecond() -  o2.getSecond();
            }
        });
        for(ThoiGian x : a)
            System.out.println(x);
    }
}
