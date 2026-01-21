public class RecursionProblems {

    // 1. Factorial
    public static int factorial(int n) {
        if (n == 0 || n == 1)          // Base case
            return 1;
        return n * factorial(n - 1);   // Recursive case
    }

    // 2. Fibonacci
    public static int fibonacci(int n) {
        if (n == 0)                    // Base case
            return 0;
        if (n == 1)
            return 1;
        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive case
    }

    // 3. Sum of array
    public static int arraySum(int[] arr, int n) {
        if (n == 0)                    // Base case
            return 0;
        return arr[n - 1] + arraySum(arr, n - 1); // Recursive case
    }

    // 4. Check sorted array
    public static boolean isSorted(int[] arr, int index) {
        if (index == arr.length - 1)   // Base case
            return true;

        if (arr[index] > arr[index + 1])
            return false;

        return isSorted(arr, index + 1); // Recursive case
    }

    // 5. Find minimum
    public static int findMin(int[] arr, int n) {
        if (n == 1)                    // Base case
            return arr[0];
        return Math.min(arr[n - 1], findMin(arr, n - 1)); // Recursive case
    }

    // 5. Find maximum
    public static int findMax(int[] arr, int n) {
        if (n == 1)                    // Base case
            return arr[0];
        return Math.max(arr[n - 1], findMax(arr, n - 1)); // Recursive case
    }
}
