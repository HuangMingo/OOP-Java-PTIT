public class Phim {
    public static int cnt = 1;
    private String id, name, ngayKhoichieu;
    TheLoai theLoai;
    private int soTapPhim;
    public Phim(TheLoai theLoai, String ngayKhoichieu, String name, int soTapPhim ){
        this.id = String.format("P%03d", cnt++);
        this.theLoai = theLoai;
        this.ngayKhoichieu = ngayKhoichieu;
        this.name = name;
        this.soTapPhim = soTapPhim;

    }

    public String getNgayKhoichieu() {
        String[] p = this.ngayKhoichieu.split("/");
        String ans = "";
        for(int i = 2; i >= 0; i--)
            ans += p[i];
        return ans;
    }

    public String getName() {
        return name;
    }

    public int getSoTapPhim() {
        return soTapPhim;
    }

    public String toString(){
        return this.id + " " + theLoai.getName() + " " + this.ngayKhoichieu + " " + this.name + " " + this.soTapPhim;
    }

}
