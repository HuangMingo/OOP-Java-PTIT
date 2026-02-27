import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
public class Bai3 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DANHSACH.txt"));
        int t = sc.nextInt();
        sc.nextLine();
        HashMap<String, Integer> m = new HashMap<>();
        while(t-- > 0){
            String s = sc.nextLine();
            s = s.trim();
            s = s.toLowerCase();
            String[] word = s.split("\\s+");
            int n = word.length;
            String name = word[n - 1];
            String email = name;
            for(int i = 0; i < n - 1; i++)
                email += word[i].charAt(0);
            if(m.get(email) == null)
                m.put(email, 1);
            else {
                m.put(email, m.get(email) + 1);
                email += m.get(email);
            }
            System.out.println(email + "@ptit.edu.vn");
        }
    }
}
