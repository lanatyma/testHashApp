package max;


import java.util.Arrays;

public class StackTest {

    public static void main(String[] args) {

        Abstract random = new Abstract();
        Sort sort = new Sort();

        int[] array = {10, 7, 2, 11, 5, 13, 2, 3};

        random.random();

        System.out.println("Before");
        for (int var : array) {
            System.out.print(var + " ");
        }
        sort.quickSort(array, 0, array.length - 1);
        System.out.println();
        System.out.println("After");

        for (int var : array) {
            System.out.print(var + " ");
        }


//        Stack<Integer> stack = new Stack<>();
//        System.out.println(stack.pop());
//
//        for (int i = 0; i < 20; i++) {
//            stack.push(i);
//
//        }
//        System.out.println("After push");
//        System.out.println(stack.pop());
//        System.out.println(stack.pop());
//        stack.push(350);
//        stack.push(400);
//        System.out.println(stack.pop());
//        System.out.println(stack);


    }
}
