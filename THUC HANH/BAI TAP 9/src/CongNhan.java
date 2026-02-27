public class CongNhan {
    private String id, name, gioVao, gioRa, trangThai;
    public CongNhan(String id, String name, String gioVao, String gioRa){
        this.id = id;
        this.name  = name.trim();
        this.gioVao = gioVao;
        this.gioRa = gioRa;
    }
    public String tinhGio(){
        int inHour = Integer.parseInt(this.gioVao.substring(0, 2));
        int inMinute = Integer.parseInt(this.gioVao.substring(3, 5));
        int outHour = Integer.parseInt(this.gioRa.substring(0, 2));
        int outMinute = Integer.parseInt(this.gioRa.substring(3, 5));
        long phutLam = outHour * 60 + outMinute - inHour * 60 - inMinute - 60;
        if(phutLam >= 8 * 60)
            this.trangThai = "DU";
        else
            this.trangThai = "THIEU";
        long gio = phutLam / 60;
        long phut = phutLam % 60;
        return String.format("%d gio %d phut", gio, phut);
    }
    public String getId() {
        return id;
    }
    public String toString(){
        return this.id + " " + this.name + " " + this.tinhGio() + " " + this.trangThai;
    }
}
