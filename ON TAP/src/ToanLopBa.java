
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADMINN
 */
public class ToanLopBa {
    public static boolean check(int a, String op, int b, int ans){
        if(op.equals("+"))
            return a + b == ans;
        if(op.equals("-"))
            return a - b == ans;
        if(op.equals("*"))
            return a * b == ans;
        if(op.equals("/"))
            return a / b == ans;
        return false;

    }
    public static ArrayList<String> gennum(String s){
        ArrayList<String> a = new ArrayList<>();
        if(s.charAt(0) == '?'){
            for(int i = 1; i <= 9; i ++) {
                String t = String.valueOf(i) + s.substring(1);
                a.add(t);
            }
        }
        else {
            a.add(s);
        }
        ArrayList<String> r = new ArrayList<>();
        if(s.charAt(1) == '?'){
            for(String x : a){
                for(int i = 0; i <= 9; i++){
                    String t = x.substring(0, 1) + String.valueOf(i) ;
                    r.add(t);
                }
            }
        }
        else{
            for(String x : a)
                r.add(x);
        }
        return r;
    }
    public static ArrayList<String> geno(String s){
        ArrayList<String> a = new ArrayList<>();
        if(s.equals("?")){
            a.add("+");
            a.add("-");
            a.add("*");
            a.add("/");
        }
        else a.add(s);
        return a;
    }
    public static String solve(String s){
        String[] a = s.split("\\s+");
        ArrayList<String> num1 = gennum(a[0]),
                num2 = gennum(a[2]),
                ans = gennum(a[4]);
        ArrayList<String> op = geno(a[1]);
//        System.out.printf("%d %d %d %d ", num1.size(), num2.size(), ans.size(), op.size());
        for(String x : num1){
            for(String y : num2){
                for(String z : op){
                    for(String t : ans){
                        if(check(Integer.parseInt(x), z, Integer.parseInt(y), Integer.parseInt(t)))
                            return String.format("%s %s %s = %s", x, z, y, t);
                    }
                }
            }

        }
        return "WRONG PROBLEM!";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            System.out.println(solve(s));
        }



        sc.close();
    }
}

