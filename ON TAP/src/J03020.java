
import java.util.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMINN
 */
public class J03020 {
    public static boolean check(String s){
        String t = "";
        for(int i = s.length() - 1; i >= 0; i--){
            t += s.charAt(i);
        }
        return s.equals(t);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int t = Integer.parseInt(sc.nextLine());
        LinkedHashMap<String, Integer> a = new LinkedHashMap<>();
        int maxlen = 0;
        String ans = "";
        while(sc.hasNext()){
            String s = sc.nextLine();
            for(String x : s.split("\\s+")){
                if(check(x))
                {
                    a.put(x, a.getOrDefault(x, 0) + 1);
                    if(x.length() > maxlen){
                        maxlen = x.length();
                    }

                }
            }

        }
        for(Map.Entry<String, Integer> x : a.entrySet()){
            if(x.getKey().length() == maxlen){
                System.out.printf("%s %d\n", x.getKey(), x.getValue());
            }
        }
        sc.close();
    }
}
