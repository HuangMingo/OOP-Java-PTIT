package LUONGMUATRUNGBINH;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        LinkedHashMap<String, Tram> a = new LinkedHashMap<>();
        for(int i = 1; i <= t; i++){
            String name = sc.nextLine(),
                    start = sc.nextLine(), end = sc.nextLine();
            double luongmua = Double.parseDouble(sc.nextLine());
            if(!a.containsKey(name)){
                a.put(name, new Tram(i, name, start, end, luongmua));
            }
            else {
                a.get(name).add(start, end, luongmua);
            }
        }
        for(Tram x : a.values())
            System.out.println(x);
    }
}
