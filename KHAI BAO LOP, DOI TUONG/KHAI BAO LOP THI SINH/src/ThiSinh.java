public class ThiSinh {
    public String name, birthDate;
    public double d1, d2, d3;
    public ThiSinh(String name, String birthDate,  double d1, double d2, double d3){
        this.name = name;
        this.birthDate = birthDate;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }
    public void print(){
        System.out.printf("%s %s %.1f", name, birthDate, d1 + d2 + d3);
    }
}
