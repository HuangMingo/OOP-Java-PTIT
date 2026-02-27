import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectange hcn = new Rectange(sc.nextInt(), sc.nextInt(), sc.next());
        hcn.setColor();
        if(hcn.getWidth() > 0 && hcn.getHeight() > 0){
            System.out.printf("%d %d %s", hcn.findPerimeter(), hcn.findArea(), hcn.getColor());
        }
        else
            System.out.println("INVALID");
    }
}
