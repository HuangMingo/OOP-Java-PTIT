import java.util.*;
public class ChuanHoaXauHoTen2 {
    public static String edit(String s){
        String s1 = s.substring(0, 1);
        String s2 = s.substring(1, s.length());
        s1 = s1.toUpperCase();
        return s1 + s2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String name = sc.nextLine();
            name = name.toLowerCase();
            name = name.trim();
            String[] word = name.split("\\s+");
            word[0] = word[0].toUpperCase();
            for(int i = 1; i < word.length; i++){
                word[i] = edit(word[i]);
            }
            for(int i = 1; i < word.length; i++) {
                System.out.printf("%s", word[i]);
                if(i != word.length - 1)
                    System.out.printf(" ");
            }
            System.out.println(", " + word[0]);
        }

    }
}
