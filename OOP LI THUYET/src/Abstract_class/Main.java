package Abstract_class;
abstract class DongVat{
    public abstract void noi();
    public void ngu(){
        System.out.println("Dong vat dang ngu");
    }
}
class Meo extends DongVat{
    @Override
    public void noi() {
        System.out.println("meo keu meomeo");
    }
}
public class Main {
    public static void main(String[] args) {
        DongVat dongVat = new Meo();
        dongVat.ngu();
    }


}
