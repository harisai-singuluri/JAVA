public class Recursion {
    public static int linearSearch(int[] arr, int index, int key) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == key) {
            return index;
        }
        return linearSearch(arr, index + 1, key);
    }

    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50};
        int key = 30;
        int result = linearSearch(array, 0, key);

        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }
}
