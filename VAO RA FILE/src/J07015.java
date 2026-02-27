//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.io.ObjectInputStream;
//import java.util.ArrayList;
//
//public class J07015 {
//    public static void main(String[] args) throws IOException {
//            ObjectInputStream in = new ObjectInputStream(new FileInputStream("DATA.IN"));
//            ArrayList<Integer> ds = (ArrayList<Integer>)in.readObject("");
//            int a[] = new int[10000];
//            for(Integer x : ds){
//            if(ngto(x))
//                a[x] ++;
//        }
//        for(int i = 0; i < 10000; i++){
//            if(a[i] > 0){
//                System.out.println(i + " " + a[i]);
//            }
//        }
//    }
//    public static boolean ngto(int x){
//        for(int i = 2; i <= Math.sqrt(x); i++)
//            if(x % i == 0)
//                return false;
//        return x > 1;
//    }
//}
