package J07036;

public class BangDiem {
    private SinhVien sinhVien;
    private MonHoc monHoc;
    private String diem;

    public BangDiem(SinhVien sinhVien, MonHoc monHoc, String diem) {
        this.sinhVien = sinhVien;
        this.monHoc = monHoc;
        this.diem = diem;
    }

    public SinhVien getSinhVien() {
        return sinhVien;
    }

    public MonHoc getMonHoc() {
        return monHoc;
    }

    public String getDiem() {
        return diem;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s            %s %s",
                this.sinhVien.getId(), this.sinhVien.getName(),
                this.monHoc.getId(), this.monHoc.getName(), this.diem);
    }
}
