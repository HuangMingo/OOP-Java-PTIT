package danhsachsinhvien1;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SinhVien implements Serializable {
    private String ma, ten, lop;
    private Date ngaysinh;
    private float gpa;


    public SinhVien(int id, String name, String lop, String ns, float gpa) throws ParseException {
        this.ma = String.format("B20DCCN%03d", id);
        this.ten = name;
        this.lop = lop;
        SimpleDateFormat s = new SimpleDateFormat("dd/MM/yyyy");
        this.ngaysinh = s.parse(ns);
        this.gpa = gpa;
    }
    @Override
    public String toString() {
        SimpleDateFormat s = new SimpleDateFormat("dd/MM/yyyy");
        return String.format("%s %s %s %s %.2f", ma, ten, lop, s.format(ngaysinh), gpa);
//        return id + " " + name + " " + lop + " " + s.format(ns) + " " + String.format("%.2f", gpa);
    }
}
