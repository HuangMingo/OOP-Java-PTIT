import java.util.*;

public class DrivenClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<SinhVien> list = new ArrayList<>();
        for(int i = 0; i < n; i++){
            String id = sc.nextLine();
            String ten = sc.nextLine();
            String lop = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());
            list.add(new SinhVien(id, ten, lop, gpa));

        }
        //Anonymous inner class
//        Collections.sort(list, new Comparator<SinhVien>() {
//            @Override
//            public int compare(SinhVien o1, SinhVien o2) {
//                return o1.getName().compareTo(o2.getName());
//            }
//        });

//        Bieu thuc lambda
//        Collections.sort(list, (SinhVien o1, SinhVien o2)->o1.getName().compareTo(o2.getName()));
        Collections.sort(list, new SortByName());
        for(SinhVien x : list){
            System.out.println(x);
        }
    }
}
