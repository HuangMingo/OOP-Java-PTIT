
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMINN
 */
public class J08011 {
    public static boolean check(String s){
        for(int i = 0; i < s.length() - 1; i++){
            if(s.charAt(i + 1) < s.charAt(i))
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        while(sc.hasNext()){
            String s = sc.nextLine();
            for(String x : s.split("\\s+")){
                if(check(x))
                map.put(x, map.getOrDefault(x, 0) + 1);
            }
        }
        ArrayList<Map.Entry<String, Integer>> a = new ArrayList(map.entrySet());
        Collections.sort(a, new Comparator<Map.Entry<String, Integer>>(){
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return Integer.compare(o2.getValue(), o1.getValue());
            }
        });
//        System.out.println(a.size());
        for(Map.Entry<String, Integer> x : a){
            System.out.printf("%s %d\n", x.getKey(), x.getValue());
        }
    }
}
