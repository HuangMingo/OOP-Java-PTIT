public class ThiSinh {
    private String  id, name, trungTuyen;
    private double math, physics, chemistry, diemUuTien;
    public ThiSinh(String id, String name, double math, double physics, double chemistry) {
        this.id = id;
        this.name = name;
        this.math = math;
        this.physics = physics;
        this.chemistry = chemistry;
        String tmp = id.substring(0, 3);
        if(tmp.compareTo("KV1") == 0)
            this.diemUuTien = 0.5;
        else if(tmp.compareTo("KV2") == 0)
            this.diemUuTien = 1.0;
        else if(tmp.compareTo("KV3") == 0)
            this.diemUuTien = 2.5;
        if(this.math * 2 + this.physics + this.chemistry + this.diemUuTien>= 24)
            this.trungTuyen = "TRUNG TUYEN";
        else this.trungTuyen = "TRUOT";
    }
    public void print(){
        System.out.printf("%s %s ", id, name);
        if((int)diemUuTien == diemUuTien){
            System.out.printf("%.0f ", diemUuTien);
        }
        else System.out.printf("%.1f ", diemUuTien);
        double diem = math * 2 + physics + chemistry;
        if((int)diem == diem){
            System.out.printf("%.0f ", diem);
        }
        else
            System.out.printf("%.1f ", diem);
        System.out.println(trungTuyen);

    }

}
