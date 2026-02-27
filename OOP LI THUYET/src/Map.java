import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

public class Map {
    public static void main(String[] args) {
        HashMap<String, Integer> bangGia = new HashMap<>();
//    --------------------Lí thuyết--------------------
//        HashMap: Xếp vào không có thứ tự
//        LinkedHashMap: xếp theo thứ tự thêm vào
//        TreeMap: Xếp theo thứ tự tăng dần
        bangGia.put("Gà", 15000);
        bangGia.put("Tái nạm", 25000);
        bangGia.put("Tái", 20000);
        System.out.println(bangGia.get("Tái nạm"));
        System.out.println(bangGia.values());
        for(String pho : bangGia.keySet())
            System.out.println(pho + " - " + bangGia.get(pho));
        System.out.println(bangGia.containsKey("Gân"));
        System.out.println(bangGia.containsValue(15000));
        System.out.println(bangGia.get("Gân"));
        System.out.printf("");
    }
}
