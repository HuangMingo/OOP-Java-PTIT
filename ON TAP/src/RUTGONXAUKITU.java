import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;
public class RUTGONXAUKITU {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = s.length();
        Stack<Character> st = new Stack<>();
        String ans = "";
        for(int i = 0; i < n; i++){
            if(st.isEmpty() || st.peek() != s.charAt(i)){
                st.push(s.charAt(i));
            }
            else {
                while (!st.isEmpty() && st.peek() == s.charAt(i)) {
                    st.pop();
                }
            }
        }
        if(st.empty())
            System.out.println("Empty String");
        else{
            while(!st.empty()){
                ans = st.peek() + ans;
                st.pop();
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
