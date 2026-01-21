public class binarySearchRecursive {

    public static int search(int[] arr, int low, int high, int key) {
        if (low > high)
            return -1;

        int mid = (low + high) / 2;

        if (arr[mid] == key)
            return mid;
        else if (arr[mid] < key)
            return search(arr, mid + 1, high, key);
        else
            return search(arr, low, mid - 1, key);
    }
}
