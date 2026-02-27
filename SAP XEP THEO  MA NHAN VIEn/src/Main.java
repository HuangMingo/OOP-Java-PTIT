import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
class SinhVien {
    private String maSinhVien, hoVaTen, lop, email;

    public SinhVien(String maSinhVien, String hoVaTen, String lop, String email) {
        this.maSinhVien = maSinhVien;
        this.hoVaTen = hoVaTen;
        this.lop = lop;
        this.email = email;
    }

    public String getMaSinhVien() {
        return maSinhVien;
    }

    @Override
    public String toString() {
        return this.maSinhVien + ' ' + this.hoVaTen + " " + " " + this.lop + " " + this.email;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<SinhVien> a = new ArrayList<>();
        int m = 1000;
        while(sc.hasNextLine()){
            String id = sc.nextLine();
            String name = sc.nextLine();
            String lop = sc.nextLine();
            String email = sc.nextLine();
            a.add(new SinhVien(id, name, lop, email));
        }
        a.sort(new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                return o1.getMaSinhVien().compareTo(o2.getMaSinhVien());
            }
        });
        for(SinhVien x : a)
            System.out.println(x);
    }
}
