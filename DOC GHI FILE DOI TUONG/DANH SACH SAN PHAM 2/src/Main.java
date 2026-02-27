import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("SANPHAM.in"));
        int t = Integer.parseInt(sc.nextLine());
        ArrayList<Product> a = new ArrayList<>();
        while(t-- > 0){
            a.add(new Product(sc.nextLine(), sc.nextLine(), Integer.parseInt(sc.nextLine()), Integer.parseInt(sc.nextLine())));

        }
        Collections.sort(a, new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                if(o1.getGiaBan() != o2.getGiaBan())
                    return Integer.compare(o2.getGiaBan(), o1.getGiaBan());
                return o1.getId().compareTo(o2.getId());
            }

        });
        for(Product it : a)
            System.out.println(it);
    }
}
