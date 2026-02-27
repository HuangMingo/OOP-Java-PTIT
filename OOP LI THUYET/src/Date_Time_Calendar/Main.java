package Date_Time_Calendar;

import org.w3c.dom.ls.LSOutput;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
//        --------------Hàm lấy thời gian hiện tại-----------------------
        long t1 = System.currentTimeMillis();
        for(int i = 0; i < 100; i++)
            System.out.println("TEST");
        long t2 = System.currentTimeMillis();
        System.out.println("Truoc khi chay for " + t1);
        System.out.println("Sau khi chay for " + t2);
        System.out.println("Thoi gian " + (t2 - t1) + "mls");
//    ----------------------TimeUnit: chuyển đổi đơn vị thời gian--------------
        System.out.println("----------------------TimeUnit: chuyển đổi đơn vị thời gian--------------");
        System.out.println("Yêu em 3000 năm = " + TimeUnit.DAYS.toSeconds(3000 * 365));
        System.out.println("24h = " + TimeUnit.HOURS.toMinutes(24));
//    -----------------sql.Date---------------------
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//        Date d = new Date(9999538L);
        Date d = new Date(System.currentTimeMillis());
        System.out.println(sdf.format(d));

//        ----------Calendar----------
        System.out.println("------------Caldendar------------");
        Calendar c = Calendar.getInstance();
        c.add(Calendar.MONTH, 2);
        System.out.println(c.get(Calendar.DATE) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.YEAR));
        System.out.println(c);
//        ---------Viet chuong trinh nhap ngay, thang, nam sinh va in ra so tuoi---------------
        System.out.println("---------Viet chuong trinh nhap ngay, thang, nam sinh va in ra so tuoi---------------");
        System.out.println("Nhap vao ngay sinh");
        Scanner sc = new Scanner(System.in);
        int day = sc.nextInt(), month = sc.nextInt(), year = sc.nextInt();
        Calendar birthday = Calendar.getInstance();
        birthday.set(year, month - 1, day);
        Calendar now = Calendar.getInstance();
        int tuoi = now.get(Calendar.YEAR) - birthday.get(Calendar.YEAR);
        System.out.println(tuoi);


    }




}
