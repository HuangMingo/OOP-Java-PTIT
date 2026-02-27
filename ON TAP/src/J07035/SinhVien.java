package J07035;

public class SinhVien {
    private String id, name, lop, email;

    public SinhVien(String id, String name, String lop, String email) {
        this.id = id;
        this.name = chuanhoa(name);
        this.lop = lop;
        this.email = email;
    }
    public String chuanhoa(String s){
        String[] w = s.trim().toLowerCase().split("\\s+");
        String ans = "";
        for(String x : w){
            ans += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
        }
        return ans.trim();
    }
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLop() {
        return lop;
    }

    public String getEmail() {
        return email;
    }
}
