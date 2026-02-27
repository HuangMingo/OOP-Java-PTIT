import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        LinkedHashMap<User, Integer> ma = new LinkedHashMap<>();
        while(n-- > 0){
            User u = new User();
            u.setUsername(sc.next());
            u.setPassword(sc.next());
            ma.put(u, 0);
        }
        int m = sc.nextInt();
        while(m-- > 0){
            String dangNhap = sc.next();
            String matKhau = sc.next();
            for(User u : ma.keySet()){
                if(dangNhap.compareTo(u.getUsername()) == 0 && matKhau.compareTo(u.getPassword()) == 0)
                    ma.put(u, ma.get(u) + 1);
            }
        }
        for(int x : ma.values())
            System.out.printf("%d ", x);
    }
}