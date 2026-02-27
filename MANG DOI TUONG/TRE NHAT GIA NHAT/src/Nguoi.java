public class Nguoi {
    private String name, ngaySinh;


    public String getName() {
        return name;
    }

    public Nguoi(String name, String ngaySinh) {
        this.name = name;
        this.ngaySinh = ngaySinh;
    }

    public String dao(){
        String d[] = this.ngaySinh.split("/");
        return d[2] + d[1] + d[0];
    }

}
