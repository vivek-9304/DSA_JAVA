package StackList;

import java.util.Scanner;
import java.util.Stack;

public class parenthesis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> st = new Stack<>();
        String str = sc.next();
        if (str.length() % 2 == 1) {
            System.out.println("False");
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '(' || str.charAt(i) == '{' || str.charAt(i) == '[') {
                char a = str.charAt(i);
                st.push(a);
            } else {
                if (str.charAt(i) == ')' && st.peek() == '(')
                    st.pop();
                else if (str.charAt(i) == '}' && st.peek() == '{')
                    st.pop();
                else if (str.charAt(i) == ']' && st.peek() == '[')
                    st.pop();
//                else
//                    System.out.println("False");
            }
        }
        if (st.isEmpty())
            System.out.println("True");
        else
            System.out.println("False");
    }
}
