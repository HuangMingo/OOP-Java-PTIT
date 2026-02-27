import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        ArrayList<MatHang> list = new ArrayList<>();
        while(t-- > 0){
            String name = sc.nextLine();
            String donVi = sc.nextLine();
            int giaMua = Integer.parseInt(sc.nextLine()), giaBan = Integer.parseInt(sc.nextLine());
            list.add(new MatHang(name, donVi, giaMua, giaBan));

        }
        Collections.sort(list, new Comparator<MatHang>() {
            @Override
            public int compare(MatHang o1, MatHang o2) {
                return o2.getLoiNhuan() - o1.getLoiNhuan();
            }
        });
        for(MatHang x : list)
            System.out.println(x);
    }
}
