import java.util.Scanner;
import java.util.Stack;

public class J02017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        for(int i = 0; i < n; i++){
            if(st.empty()){
                st.add(a[i]);
            }
            else{
                int x = st.peek();
                if(((x + a[i]) & 1) == 0){
                    st.pop();
                }
                else st.add(a[i]);
            }
        }
        System.out.println(st.size());

    }
}
