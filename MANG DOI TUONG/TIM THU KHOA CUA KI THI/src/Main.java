

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<SinhVien> l = new ArrayList<>();
        while(t-- > 0){
            l.add(new SinhVien(sc.nextLine(), sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble()));
            sc.nextLine();
        }
        Collections.sort(l, new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                if(o1.getTongDiem() != o2.getTongDiem())
                    return Double.compare(o2.getTongDiem(), o1.getTongDiem());
                else return o1.getId().compareTo(o2.getId());
            }
        });
        double tmp = l.get(0).getTongDiem();
        for(SinhVien it : l){
            if(it.getTongDiem() == tmp)
                System.out.println(it);
        }
    }
}
