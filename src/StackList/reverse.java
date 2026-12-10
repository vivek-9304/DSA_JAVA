package StackList;

import java.util.Scanner;
import java.util.Stack;

public class reverse {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Character> st = new Stack<>();
        String str = sc.next();
        for (int i = 0; i < str.length(); i++) {
            st.push(str.charAt(i));
        }
        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty()) {
            ans.append(st.pop());
        }
        System.out.println(ans);
    }
}
