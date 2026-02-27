import java.util.Scanner;
public class HinhVuong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maxx = 0, minx = 1000000000, maxy = 0, miny = 1000000000;
        for(int i = 1; i <= 4; i++){
            int x = sc.nextInt(), y = sc.nextInt();
            maxx = Math.max(maxx, x);
            minx = Math.min(minx, x);
            maxy = Math.max(maxy, y);
            miny = Math.min(miny, y);
        }
        int canh = Math.max(maxx - minx, maxy - miny);
        System.out.println(canh * canh);
    }
}
