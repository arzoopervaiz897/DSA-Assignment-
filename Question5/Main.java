import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr1 = {5, 1, 4, 2, 8};
        int[] arr2 = {5, 1, 4, 2, 8};

        // Merge Sort
        MergeSort.mergeSort(arr1, 0, arr1.length - 1);
        System.out.println("Sorted array using Merge Sort: " + Arrays.toString(arr1));

        // Quick Sort
        QuickSort.quickSort(arr2, 0, arr2.length - 1);
        System.out.println("Sorted array using Quick Sort: " + Arrays.toString(arr2));
    }
}
