public class GameThu {
    private String id, name, gioVao, gioRa;
    public GameThu(String id, String name, String gioVao, String gioRa){
        this.id = id;
        this.name = name;
        this.gioVao = gioVao;
        this.gioRa = gioRa;
    }
    public int phutChoi(){
        int inHour = Integer.parseInt(this.gioVao.substring(0, 2));
        int inMinute = Integer.parseInt(this.gioVao.substring(3, 5));
        int outHour = Integer.parseInt(this.gioRa.substring(0, 2));
        int outMinute = Integer.parseInt(this.gioRa.substring(3, 5));
        int soPhut = outHour * 60 + outMinute - inHour * 60 - inMinute;
        return soPhut;
    }
    public String tinhGio(){
        int gio = this.phutChoi() / 60;
        int phut = this.phutChoi() % 60;
        return String.format("%d gio %d phut", gio, phut);
    }

    public String toString(){
        return this.id + "  " + this.name + " " + this.tinhGio();
    }
}
