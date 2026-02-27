public class GiaoVien {
    private String id, name;
    private int luongCoBan, phuCap, thuNhap, bacLuong;
    public GiaoVien(String id, String name, int luongCoBan){
        this.id = id;
        this.name = name;
        this.luongCoBan = luongCoBan;
        String s1 = id.substring(0, 2);
        String s2 = id.substring(2);
        if(s1.equals("HT"))
            this.phuCap = 2000000;
        if(s1.equals("HP"))
            this.phuCap = 900000;
        if(s1.equals("GV"))
            this.phuCap = 500000;
        this.bacLuong = Integer.valueOf(s2);
        this.thuNhap = this.luongCoBan * this.bacLuong + this.phuCap;

    }
    public void print(){
        System.out.printf("%s %s %d %d %d\n", id, name, bacLuong, phuCap, thuNhap);
    }
}
