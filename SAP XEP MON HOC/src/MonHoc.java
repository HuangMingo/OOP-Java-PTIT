public class MonHoc {
    private String id, name, hinhThuc;
    public MonHoc (String id, String name, String hinhThuc ){
        this.id = id;
        this.name = name;
        this.hinhThuc = hinhThuc;
    }
    public String getId() {
        return id;
    }
    public int compareTo(MonHoc other){
        return this.id.compareTo(other.id);
    }
    public void print(){
        System.out.printf("%s %s %s\n", id, name, hinhThuc);
    }
}
