import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MUAHANG.in"));
        while(sc.hasNext()){
            int n = Integer.parseInt( sc.nextLine());
            ArrayList<SanPham> listSanPham = new ArrayList<>();
            ArrayList<KhachHang> listKhachHang = new ArrayList<>();
            for(int i = 0; i < n; i++){
                listSanPham.add(new SanPham(sc.nextLine(), sc.nextLine(),
                        Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine())));
            }
            int m = Integer.parseInt(sc.nextLine());
            for(int i = 0; i < m; i++){
                String ten = sc.nextLine(), dc = sc.nextLine(), id = sc.nextLine();
                for(SanPham s : listSanPham){
                    if(s.getId().equals(id)){
                        listKhachHang.add(new KhachHang(ten, dc, s
                                , Integer.parseInt(sc.nextLine()), sc.nextLine()));

                    }
                }
            }
            Collections.sort(listKhachHang, new Comparator<KhachHang>() {
                @Override
                public int compare(KhachHang o1, KhachHang o2) {
                    int[] a = new int[3];
                    int[] b = new int[3];
                    String[] p1 = o1.ngayBaoHanh().split("/");
                    String[] p2 = o2.ngayBaoHanh().split("/");
                    for(int i = 0; i < 3; i++){
                        a[i] = Integer.parseInt(p1[i]);
                        b[i] = Integer.parseInt(p2[i]);
                    }
                    for(int i = 2; i >= 0; i--){
                        if(a[i] != b[i])
                            return Integer.compare(a[i], b[i]);
                    }
                    return o1.getId().compareTo(o2.getId());
                }
            });
            for(KhachHang k : listKhachHang){
                System.out.println(k);
            }
        }
    }
}
