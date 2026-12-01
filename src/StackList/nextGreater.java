package StackList;

import java.util.Scanner;
import java.util.Stack;

public class nextGreater {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[6];
        for (int i = 0; i < 6; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if (arr[i] < arr[i + 1])
                st.push(5);
        }
    }
}
