import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Scanner;

public class TINHTIENPHONG {
    public static class KhachHang{
        private String name, sophong, id;
        private Date start, end;
        private long thanhtien, songay;
        public String chuanhoa(String name){
            name = name.toLowerCase();
            String[] w = name.trim().split("\\s+");
            String ans = "";
            for(String  x : w){
                ans += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
            }
            ans = ans.trim();
            return ans;
        }

        public KhachHang(int cnt, String name, String sophong, String start, String end, int them) throws ParseException {
            this.id = String.format("KH%02d", cnt);
            this.name = chuanhoa(name);
            this.sophong = sophong;
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            this.start = sdf.parse(start);
            this.end = sdf.parse(end);
            String tang = sophong.substring(0, 1);
            this.songay = (this.end.getTime() - this.start.getTime()) / (24 * 60 * 60 * 1000) + 1;
            if(tang.equals("1")){
                this.thanhtien = 25 * this.songay + them;
            }
            else if(tang.equals("2")){
                this.thanhtien = 34 * this.songay + them;
            }
            else if(tang.equals("3")){
                this.thanhtien = 50 * this.songay + them;
            }
            else if(tang.equals("4")){
                this.thanhtien = 80 * songay + them;
            }

        }

        @Override
        public String toString() {
            return id + " " + name + " " + sophong + " " + songay + " " + thanhtien;
        }

        public long getThanhtien() {
            return thanhtien;
        }
    }

    public static void main(String[] args) throws FileNotFoundException, ParseException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        sc.nextLine();
        ArrayList<KhachHang> a = new ArrayList<>();
        int cnt = 1;
        while(sc.hasNextLine()){
            String name = sc.nextLine(),
                sophong = sc.nextLine(),
                start = sc.nextLine(),
                end = sc.nextLine();
            int them = Integer.parseInt(sc.nextLine());
            a.add(new KhachHang(cnt++, name, sophong, start, end, them));
        }
        a.sort(new Comparator<KhachHang>() {
            @Override
            public int compare(KhachHang o1, KhachHang o2) {
                return Long.compare(o2.getThanhtien(), o1.getThanhtien());
            }
        });
        for(KhachHang x : a){
            System.out.println(x);
        }
    }
}
