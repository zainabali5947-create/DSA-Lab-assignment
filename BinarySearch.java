package BinarySearch;

public class BinarySearch {
    public static int BinarySearch(int arr[], int size, int key){
        int l = 0;
        int h = size-1;
        while(l<=h){
            int mid = (l+h)/2;
            if(key==arr[mid]){
                return mid;
            }
            if(key>arr[mid]){
                l = mid+1;
            }
            if(key<arr[mid]){
                h = mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] Arr = {10, 12, 15, 17, 21, 26, 33, 38, 41, 49, 50};
        int result = BinarySearch(Arr, 11, 25);
        if(result!=-1)
            System.out.println("Element found at index: "+result);
        else
            System.out.println("Element not found!");
    }
}
