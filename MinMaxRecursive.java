public class MinMaxRecursive {
    static int findMin(int[] arr, int index) {
        if (index == arr.length - 1)
            return arr[index];
        int minOfRest = findMin(arr, index + 1);
        return Math.min(arr[index], minOfRest);
    }
    static int findMax(int[] arr, int index) {
        if (index == arr.length - 1)
            return arr[index];
        int maxOfRest = findMax(arr, index + 1);
        return Math.max(arr[index], maxOfRest);
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7};
        int min = findMin(arr, 0);
        int max = findMax(arr, 0);
        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
    }
}

