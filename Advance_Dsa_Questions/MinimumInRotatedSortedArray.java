package Advance_Dsa_Questions;

public class MinimumInRotatedSortedArray {
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2,3};
        System.out.println(findMin(arr));
    }
    public static int findMin(int arr[]){
        int low = 0;
        int high = arr.length-1;
        while (low<high) {
            int mid = low + (high-low)/2;
            if(arr[high]<arr[mid]){
                low = mid+1;
            }else{
                high=mid;
            }
        }
        return arr[low];
    }
}
