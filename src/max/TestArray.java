package max;

public class TestArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3};
        for (int i = 0; i < arr1.length; i++) {
            int element = arr1[i];
            System.out.print(element);
            element += 5;
            System.out.println(element);
        }
        System.out.println();
        for (int element : arr1) {
            System.out.print(element);
        }
        System.out.println();
    }
}
