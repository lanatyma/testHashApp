package max;

import java.util.ArrayList;

public class Sort {


    Sort() {

    }

    public void insertionSort(int[] array) {

        for (int i = 1; i < array.length; i++) {
            int target = array[i];
            int j = i - 1;
            while (j >= 0 && target < array[j]) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = target;
        }
    }

    public void selectionSort(int[] array) {
        int index = 0;

        for (int i = 0; i < array.length - 1; i++) {
            int min = array[i];
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < min) {
                    min = array[j];
                    index = j;
                }
            }
            if (min != array[i]) {
                array[index] = array[i];
                array[i] = min;
            }
        }
    }

    public void bubleSort(int[] array) {
        int changeCounter;
        do {
            changeCounter = 0;
            for (int i = 0; i < array.length - 1; i++) {
                if (array[i] > array[i + 1]) {
                    swap(array, i, i + 1);
                    changeCounter++;
                }
            }
        } while (changeCounter > 0);
    }

    public int[] quickSort(int[] array, int start, int end) {

        if (start >= end) {
            return array;
        }

        int left = start;
        int right = end;

        int pivot = (left + right) / 2;

        while (left < right) {
            while (array[left] <= array[pivot] && left < pivot) left++;
            while (array[right] >= array[pivot] && right > pivot) right--;

            if (left < right) {
                swap(array, left, right);
                if (left == pivot) pivot = right;
                else if (right == pivot) pivot = left;
            }
        }

        quickSort(array, start, pivot);
        quickSort(array, pivot + 1, end);


        return array;
    }

    private void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }


}
