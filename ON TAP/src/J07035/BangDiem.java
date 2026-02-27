package J07035;

public class BangDiem {
    private SinhVien sv;
    private MonHoc mh;
    private double diem;
    private String Diem;

    public BangDiem(SinhVien sv, MonHoc mh, String diem) {
        this.sv = sv;
        this.mh = mh;
        this.diem = Double.parseDouble(diem);
        this.Diem = diem;
    }

    public SinhVien getSv() {
        return sv;
    }

    public MonHoc getMh() {
        return mh;
    }

    public double getDiem() {
        return diem;
    }

    @Override
    public String toString() {
        return this.getSv().getId() + " "+ this.getSv().getName() + " " + this.getSv().getLop() + " "+ this.Diem;
    }

}
