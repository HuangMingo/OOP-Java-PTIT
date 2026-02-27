public class CongNhan {
    private String id, name, in, out, trangThai, minute;
    public CongNhan(id, name, in, out){
        this.id = id;
        this.name  =name;
        this.in = in;
        this.out = out;
    }
    public int tinh(){
        String[] s = in.split(":");
        String[] e = out.split(":");
        int sh = Integer.parseInt(s[0]), sm = Integer.parseInt(s[1]);
        int eh = Integer.parseInt(e[0]), em = Integer.parseInt(e[1]);
        return (eh * 60 + em) - (sh *60) + sm;


    }
    public String getTrangThai() {
        return minute >= 8 * 60 - 60 ? "DU" : "THIEU";
    }

}
