public class Main {

    public static void main(String[] args) {

        int[] arr1 = {2, 4, 6, 8};
        int[] arr2 = {3, 5, 7, 9};

        System.out.println("Factorial of 5: " +
                RecursionProblems.factorial(5));

        System.out.println("Fibonacci at position 6: " +
                RecursionProblems.fibonacci(6));

        System.out.println("Sum of array elements: " +
                RecursionProblems.arraySum(arr1, arr1.length));

        System.out.println("Array is sorted: " +
                RecursionProblems.isSorted(arr2, 0));

        System.out.println("Minimum element: " +
                RecursionProblems.findMin(arr1, arr1.length));

        System.out.println("Maximum element: " +
                RecursionProblems.findMax(arr1, arr1.length));
    }
}
