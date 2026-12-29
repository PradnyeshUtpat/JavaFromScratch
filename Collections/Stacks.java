package Collections;

import java.util.Arrays;
import java.util.Stack;

public class Stacks {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<String>();
        stack.add("one");
        stack.add("two");
        stack.addLast("three");


        System.out.println(stack.getLast());

    }
}
