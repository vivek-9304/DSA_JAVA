package StackList;

import java.util.Scanner;
import java.util.Stack;

public class RemovingAdjacentElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> st = new Stack<>();
        String str = sc.next();
        st.push(str.charAt(0));
        for (int i = 1; i < str.length(); i++) {
            if (st.peek() == str.charAt(i))
                st.pop();
            else
                st.push(str.charAt(i));
        }
        System.out.println(st);
    }
}
