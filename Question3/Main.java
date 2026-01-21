public class Main {

    public static void main(String[] args) {

        int[] arr = {3, 8, 12, 20, 25, 30};

        System.out.println("Binary Search Iterative (20): " +
                binarySearchIterative.search(arr, 20));

        System.out.println("Binary Search Recursive (25): " +
                binarySearchRecursive.search(arr, 0, arr.length - 1, 25));

        System.out.println("Linear Search Recursive (12): " +
                recursiveLinearSearch.search(arr, arr.length, 12));

        System.out.println("Minimum value: " +
                findMinRecursive.findMin(arr, arr.length));

        System.out.println("Maximum value: " +
                findMaxRecursive.findMax(arr, arr.length));
    }
}
