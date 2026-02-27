import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<CongNhan> a = new ArrayList<>();
        while(t-- > 0){
            a.add(new CongNhan(sc.nextLine(), sc.nextLine(), sc.nextLine(), sc.nextLine()));
        }
        Collections.sort(a, new Comparator<CongNhan>() {
            @Override
            public int compare(CongNhan o1, CongNhan o2) {
                if(!o2.tinhGio().equals(o1.tinhGio()))
                    return o2.tinhGio().compareTo(o1.tinhGio());
                return o1.getId().compareTo(o2.getId());
            }
        });
        for(CongNhan c : a)
            System.out.println(c);
    }
}
