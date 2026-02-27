public class ThiSinh {
    private String id, name, trangThai;
    private double diem, diemUuTien;
    public ThiSinh(String id, String name, double toan, double ly, double hoa){
        this.id = id;
        this.name = chuanHoaTen(name);
        this.diem = toan * 2 + ly + hoa;
        String kv = id.substring(0, 3);
        if(kv.compareTo("KV1") == 0)
            this.diemUuTien = 0.5;
        else if(kv.compareTo("KV2") == 0)
            this.diemUuTien = 1;
        else if(kv.compareTo("KV3") == 0)
            this.diemUuTien = 2.5;
        this.diem += this.diemUuTien;
    }
    public String chuanHoaTen(String s){
        s = s.trim();
        String p[] = s.split("\\s+");
        String ans = "";
        for(String it : p){
            ans += it.substring(0, 1).toUpperCase();
            ans += it.substring(1).toLowerCase();
            ans += " ";
        }
        return ans;
    }
    public String tinhDiem(double diem){
        if((int)diem == diem)
            return String.format("%.0f", diem);
        else return String.format("%.1f", diem);
    }
    public double getDiem() {
        return diem;
    }

    @Override
    public String toString() {
        return this.id + " " + this.name + " " + tinhDiem(this.diemUuTien) + " " + tinhDiem(this.diem);
    }
}
