
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMINN
 */
public class XULIVANBAN {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s = "";

            while(sc.hasNext()){
                s += sc.nextLine();
            }
            String[] sentence = s.trim().split("[?!.]");
            for (String i : sentence){
                i = i.trim().toLowerCase();
                String ans = "";
                for(String j : i.split("\\s+")){
                    ans += j + " ";
                }
                ans = ans.substring(0, 1).toUpperCase() + ans.substring(1);
                System.out.println(ans);
                ArrayList<String> a = new ArrayList<>();
                a.sort(new Comparator<String>() {
                    @Override
                    public int compare(String o1, String o2) {
                        return 0;
                    }
                });
            }
        }
    }

}
