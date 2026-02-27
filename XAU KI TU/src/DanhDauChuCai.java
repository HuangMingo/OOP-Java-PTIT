import java.util.*;
public class DanhDauChuCai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        HashMap<Character, Integer> m = new HashMap<>();
        for(int i = 0; i < s.length(); i++)
            m.put(s.charAt(i), 0);
        System.out.println(m.size());
    }
}
