//import java.util.Scanner;
//import java.util.TreeMap;
//
//public class DemSoLanXuatHien {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//        for(int q = 1; q <= t; q++){
//            int n = sc.nextInt();
//            ap<Integer, Integer> m = new TreeMap<>();
//            while(n > 0){
//                int x = sc.nextInt();
//                m.put(x, m.getOrDefault(x, 0) + 1);
//                n--;
//            }
//            System.out.println("Test" + q + ":" );
//            for(Integer x : m.keySet()){
//                System.out.println(x + " xuat hien " + m.get(x) + "lan");
//            }
//        }
//    }
//
//}
