public class LinearSearch {
    public static int LS(int[] arr, int key){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==key)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] array = {0,2,4,6,8,10,11,13,15,17};
        int result = LS(array, 8);
        if(result!=-1)
            System.out.println("Element found at index: "+result);
        else
            System.out.println("Element not found!");
    }
}
