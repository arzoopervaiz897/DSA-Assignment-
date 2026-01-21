public class recursiveLinearSearch {

    public static int search(int[] arr, int n, int key) {
        if (n == 0)
            return -1;

        if (arr[n - 1] == key)
            return n - 1;

        return search(arr, n - 1, key);
    }
}
