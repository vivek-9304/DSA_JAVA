package StackList;

import java.util.*;

class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

class stacks {
    node head = null;

    void push(int data) {
        node temp = new node(data);
        if (head != null) {
            temp.next = head;
        }
        head = temp;
    }

    int size() {
        node temp = head;
        int size = 0;
        if (temp == null) {
            return 0;
        }
        while (temp.next != null) {
            size++;
            temp = temp.next;
        }
        return size;
    }

    int pop() {
        node temp = head;
        if (head == null) {
            System.out.println("Invalid stack");
            return -999;
        }
        int data = head.data;
        head = head.next;
        return data;

    }

    void display() {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + ", ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class stack_with_LL {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        stacks stk = new stacks();
        stk.push(10);
        stk.push(20);
        stk.push(30);
        stk.push(40);
        stk.push(50);
        stk.display();
        stk.pop();
        System.out.println(stk.pop());
        System.out.println(stk.size());
        stk.display();
    }
}
