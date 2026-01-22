package BinarySearch;

public class BnrySrchRcrsn {
    public static int BinarySearch(int arr[], int low, int high, int key){
        if(low>high){
            return -1;
        }
        int mid = (low+high)/2;
        if(key==arr[mid])
            return mid;
        if(key>arr[mid])
            return BinarySearch(arr, mid+1, high, key);
        if(key<arr[mid])
            return BinarySearch(arr, low, mid-1, key);
        return -1;
    }

    public static void main(String[] args) {
        int[] Arr = {0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        int result = BinarySearch(Arr, 0, Arr.length-1, 11);
        if(result!=-1)
            System.out.println("Element found at index: "+result);
        else
            System.out.println("ELement not found!");
    }
}
