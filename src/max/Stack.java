package max;

import java.util.Arrays;

public class Stack<T> {

    private static final int INITIAL_CAPACITY = 1;
    private Object[] stack = new Object[INITIAL_CAPACITY];
    private int length = 0;

    public Stack() {

    }

    public void push(T e) {

        if (length < stack.length) {
            stack[length] = e;
            length++;
        } else {
            Object[] newArray = new Object[length *3/2 + 1];
            System.arraycopy(stack,0,newArray,0, length);
            stack = newArray;
            stack[length] = e;
            length++;
        }
    }

    public T pop() {
        if (length != 0) {
            return (T) stack[--length];
        }
        return null;
    }

    @Override
    public String toString() {
        return "Stack{" +
                "stack=" + Arrays.toString(stack) +
                ", length=" + length +
                '}';
    }
}
