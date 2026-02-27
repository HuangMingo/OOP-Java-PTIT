package J07036;

public class SinhVien {
    private String name, id, email, lop;

    public SinhVien(String name, String id, String email, String lop) {
        this.name = chuanHoa(name.trim());
        this.id = id;
        this.email = email;
        this.lop = lop;
    }
    public String chuanHoa(String s){
        String[] w = s.toLowerCase().split("\\s+");
        String ans = "";
        for(String x : w)
            ans += x.substring(0, 1).toUpperCase() + x.substring(1) + " ";
        return ans.trim();
    }
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getLop() {
        return lop;
    }
}