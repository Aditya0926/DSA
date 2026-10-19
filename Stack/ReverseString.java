package Stack;
import java.util.*;
public class ReverseString {
    public static void main(String[] args) {
        Stack<Character> st = new Stack<>();
        String str = "JAVA";
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            st.push(ch);
        }
        //Print
        for(int i=0;i<str.length();i++){
            System.out.print(st.pop());
        }
    }
}
