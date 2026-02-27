import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.TreeMap;
public class NGUYENTOVATHUANNGHICH {
    static int[] prime = new int[10005];
    public static void sang(){
        for(int i = 2; i <= 10000; i++)
            prime[i] = 1;
        prime[0] = prime[1] = 0;
        for(int i = 2; i <= Math.sqrt(10000); i++){
            if(prime[i] == 1){
                for(int j = i * i; j <= 10000; j += i)
                    prime[j] = 0;
            }
        }
    }
    public static boolean thuannghich(int a){
        int num = 0, x = a;
        while(a != 0){
            num = num * 10 + a % 10;
            a /= 10;
        }
        if(num == x)
            return true;
        else return false;
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        sang();
        ObjectInputStream sc1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream sc2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> a = (ArrayList<Integer>) sc1.readObject();
        ArrayList<Integer> b = (ArrayList<Integer>) sc2.readObject();
        TreeMap<Integer, Integer> m1 = new TreeMap<>(), m2 = new TreeMap<>();
        for(Integer x : a){
            if(prime[x] == 1 && thuannghich(x))
                m1.put(x, m1.getOrDefault(x, 0) + 1);
        }
        for(Integer x : b){
            if(prime[x] == 1 && thuannghich(x))
                m2.put(x, m2.getOrDefault(x, 0) + 1);
        }
        for(Integer x : m1.keySet()){
            if(m2.containsKey(x))
                System.out.println(x + " " + m1.get(x) + " "+ m2.get(x));
        }
        sc1.close();
        sc2.close();
    }
}
