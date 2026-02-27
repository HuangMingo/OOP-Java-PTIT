public class TheLoai {
    private String id, name;
    public static int cnt = 1;
    public TheLoai(String name){
        this.id = String.format("TL%03d", cnt++);
        this.name = name;
    }
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public String toString(){
        return this.id + " " + this.name;
    }
}
