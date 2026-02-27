import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Scanner;

public class THOIGIANONLINELIENTUC {
    public static class SinhVien{
        private String name;
        private long on;
        public SinhVien(String name, String start, String end) throws ParseException {
            this.name = name;
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
            Date d = sdf.parse(start);
            Date d1 = sdf.parse(end);
            long sophut = (d1.getTime() - d.getTime()) / (60 * 1000);
            this.on = sophut;


        }

        @Override
        public String toString() {
            return this.name + " " + this.on;
        }

        public long getOn() {
            return on;
        }

        public String getName() {
            return name;
        }
    }
    public static void main(String[] args) throws FileNotFoundException, ParseException {
        Scanner sc = new Scanner(new File("ONLINE.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<SinhVien> a = new ArrayList<>();
        while(t-- > 0){
            String name = sc.nextLine(),
                    start = sc.nextLine(),
                    end = sc.nextLine();
            a.add(new SinhVien(name, start, end));
        }
        a.sort(new Comparator<SinhVien>() {
            @Override
            public int compare(SinhVien o1, SinhVien o2) {
                if(o1.getOn() != o2.getOn())
                    return Long.compare(o2.getOn(), o1.getOn());
                else return o1.getName().compareTo(o2.getName());
            }
        });
        for(SinhVien x : a)
            System.out.println(x);
        sc.close();
    }
}