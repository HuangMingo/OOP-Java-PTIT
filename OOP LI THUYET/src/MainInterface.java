import java.util.ArrayList;
interface DongVatCoVu{
    public static final String mauLong = "Vang";
    //Mac dinh trong java viet String mauLong = "Vang"
    void hanhDong();
}
class Cat implements DongVatCoVu{
    @Override
    public void hanhDong(){
        System.out.println("Mi Dieu dang ngoi");
    }
}
class Dog implements DongVatCoVu{
    @Override
    public void hanhDong(){
        System.out.println("Nguyen Van Dui dang chay");
    }
}
public class MainInterface {
    public static void main(String[] args) {
        ArrayList<DongVatCoVu> idols = new ArrayList<>();
        idols.add(new Cat());
        idols.add(new Dog());
//       for(DongVatCoVu x : idols){
//           x.hanhDong();
//       }
        idols.get(0).hanhDong();
        idols.get(1).hanhDong();
    }
}
