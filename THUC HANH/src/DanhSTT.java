import java.util.Scanner;
import java.util.Stack;
public class DanhSTT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            int cnt = 1;
            Stack<Integer> st = new Stack<>();
            for(int i = 0; i < s.length(); i++){
               char c = s.charAt(i);
               if(c == '(' ) {
                   st.push(cnt);
                   System.out.printf("%d ", cnt);
                   cnt++;
               }
               else if(c == ')'){
                   System.out.printf("%d ", st.peek());
                   st.pop();
               }
            }
            System.out.println();
        }
    }
}
