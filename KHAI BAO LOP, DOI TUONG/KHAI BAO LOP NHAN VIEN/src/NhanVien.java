public class NhanVien {
    private String mnv, name, gender, birthDate, address, mst, nk;
    public NhanVien(String name, String gender, String birthDate, String address,
                            String mst, String nk){
        this.mnv = "00001";
        this.name = name;
        this.gender = gender;
        this.birthDate = chuanHoa(birthDate);
        this.address = address;
        this.mst = mst;
        this.nk = chuanHoa(nk);
    }
    public String chuanHoa(String s){
        String[] part = s.split("/");
        if(part[0].length() == 1)
            part[0] = "0" + part[0];
        if(part[1].length() == 1)
            part[1] = "0" + part[1];
        return part[0] + "/" + part[1] + "/" + part[2];
    }
    public void print(){
        System.out.printf("%s %s %s %s %s %s %s\n", mnv, name, gender, birthDate, address, mst, nk);
//        System.out.println(nk);
    }
}
