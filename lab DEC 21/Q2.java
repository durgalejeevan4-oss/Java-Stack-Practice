
import java.util.*;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.hasNextLine() ? sc.nextLine() : "";

        Stack<Character> stack = new Stack<>();

        // Push every character onto the stack
        for (char c : s.toCharArray()) {
            stack.push(c);
        }

        // Pop them one by one to build the reversed string
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println(reversed);
        sc.close();
    }
}
    
    

