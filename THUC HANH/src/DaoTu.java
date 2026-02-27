import java.util.Scanner;
import java.util.Stack;

public class DaoTu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            Stack<String> st = new Stack<>();
            String p[] = s.split("\\s");
            for(String it : p){
                st.push(it);
            }
            while(!st.isEmpty()){
                System.out.printf("%s ", st.peek());
                st.pop();
            }
            System.out.println();
        }
    }
}
