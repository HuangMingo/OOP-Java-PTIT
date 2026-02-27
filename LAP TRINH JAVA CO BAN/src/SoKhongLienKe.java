import java.util.Scanner;
public class SoKhongLienKe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t= sc.nextInt();
        while(t > 0){
            String s = sc.next();
            int sum = 0;
            String check = "YES";
            for (int i = 0; i < s.length() - 1; i++){
                sum += s.charAt(i) - '0';
                if(Math.abs(s.charAt(i + 1) - s.charAt(i)) != 2){
                    check = "NO";
                    break;
                }
            }
            sum += s.charAt(s.length() - 1) - '0';
            if(check == "YES" && sum % 10 == 0){
                System.out.println("YES");;
            }
            else{
                System.out.println("NO");
            }
//            System.out.println(check + " " + sum);
            t--;
        }
    }
}
