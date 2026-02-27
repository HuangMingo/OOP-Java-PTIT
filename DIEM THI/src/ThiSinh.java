public class ThiSinh {
    private String name;
    private int soLamDung, submit;
    public ThiSinh(String name, int soLamDung, int submit){
        this.name = name;
        this.soLamDung = soLamDung;
        this.submit = submit;
    }

    public String getName() {
        return name;
    }

    public int getSoLamDung() {
        return soLamDung;
    }

    public int getSubmit() {
        return submit;
    }

    public int compareTo(ThiSinh other){
       if(this.soLamDung != other.soLamDung)
           return Integer.compare(other.soLamDung, this.soLamDung);
       if(this.submit != other.submit)
           return Integer.compare(this.submit, other.submit);
       return this.name.compareTo(other.name);

    }
    public void print(){
        System.out.printf("%s %d %d\n", name, soLamDung, submit);
    }

}
