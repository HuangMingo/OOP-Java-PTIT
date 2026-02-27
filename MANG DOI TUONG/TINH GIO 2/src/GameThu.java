import java.text.ParseException;
import java.text.SimpleDateFormat;

public class GameThu {
    private String id, name;
    private long thoiGianChoi;

    public GameThu(String id, String name, String gioVao, String gioRa) throws ParseException {
        this.id = id;
        this.name = name;
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm");
        this.thoiGianChoi = ((sdf.parse(gioRa).getTime() - sdf.parse(gioVao).getTime())) / 1000;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + thoiGianChoi / 3600 + " gio " + thoiGianChoi / 60 % 60 + " phut";
    }

    public long getThoiGianChoi() {
        return thoiGianChoi;
    }
}
