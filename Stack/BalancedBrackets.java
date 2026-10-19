package Stack;

import java.util.Scanner;
import java.util.Stack;

public class BalancedBrackets {
    public static void main(String[] args) {
        Stack<Character> st = new Stack<>();
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        sc.close();
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch == '(' || ch == '[' || ch == '{'){
                st.push(ch);
            }else{
                if(st.isEmpty()){
                    System.out.println(false);
                    return ;
                }
                char open = st.pop();
                if
                ((open == '(' && ch == ')')|| 
                 (open == '[' && ch == ']')|| 
                 (open == '{' && ch == '}')){
                }else{
                    System.out.println(false);
                    return ;
                }
            }
        }
        System.out.println(st.isEmpty());
    }
}
