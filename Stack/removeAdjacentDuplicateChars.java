package Stack;
import java.util.*;
public class removeAdjacentDuplicateChars {
    public static void main(String[] args) {
        String str = "abbaca";
        Stack<Character> st = new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(!st.isEmpty() && st.peek() == ch){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        String res = sb.reverse().toString();
        System.out.println(res);
    }
}
