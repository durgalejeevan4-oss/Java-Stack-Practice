import java.util.Stack;

public class insertionAtanyPosition {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        System.out.println(st);

        int idx=3;
        int x=99;

        Stack<Integer> temp =new Stack<>();
        while (st.size()>idx) {
           temp.push(st.pop()); 
        }
        System.out.println(temp);
        st.push(x);

        while(temp.size()>0){
            st.push(temp.pop());
        }
        System.out.println(st);
    
    }
    
}
