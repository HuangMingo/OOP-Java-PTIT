import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class KhachHang {
    public static int cnt;
    private String id, name, roomId, arriveDate, outDate;
    private int numberOfDates;
    public KhachHang(String name, String maPhong, String ngayDen, String ngayDi){
        this.id = String.format("KH%02d", cnt++);
        this.name = name;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/mm/yyyy");
        String arriveDate = formatter.format();
        this.numberOfDates = Duration.between()
    }

}
