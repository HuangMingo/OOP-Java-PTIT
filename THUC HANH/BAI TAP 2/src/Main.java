import java.net.CookieHandler;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.next()), m = Integer.parseInt(sc.next());
        sc.nextLine();
        ArrayList<TheLoai> listTheLoai = new ArrayList<>();
        ArrayList<Phim> listPhim = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            listTheLoai.add(new TheLoai(sc.nextLine()));
        }
        while(m-- > 0){
            String theLoaiId = sc.nextLine();
            for(TheLoai tl : listTheLoai){
                if(tl.getId().equals(theLoaiId))
                    listPhim.add(new Phim(tl, sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine())));
            }
        }
        Collections.sort(listPhim, new Comparator<Phim>() {
            @Override
            public int compare(Phim o1, Phim o2) {
                if(o1.getNgayKhoichieu().compareTo(o2.getNgayKhoichieu()) != 0)
                    return o1.getNgayKhoichieu().compareTo(o2.getNgayKhoichieu());
                if(o1.getName().compareTo(o2.getName()) != 0)
                    return o1.getName().compareTo(o2.getName());
                if(o1.getSoTapPhim() != o2.getSoTapPhim())
                    return Integer.compare(o2.getSoTapPhim(), o1.getSoTapPhim());
                return 0;
            }
        });
//        for(TheLoai p : listTheLoai)
//            System.out.println(p);
        for(Phim p : listPhim)
            System.out.println(p);
    }
}
