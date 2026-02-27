import java.util.Scanner;
import java.util.Stack;
public class DAYNGOACDUNGDAINHAT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0){
            String s = sc.nextLine();
            Stack<Integer> st = new Stack<>();
            int ans = 0, sz = 1;
            st.push(-1);
            for(int i = 0; i < s.length(); i++){
                if(s.charAt(i) == '('){
                    st.push(i);
                }
                else{
                    st.pop();
                    if(st.empty()){
                        st.push(i);
                    }
                    ans = Math.max(i - st.peek(), ans);
                }
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
