import java.util.Scanner;
public class Binary {

    public static int binarySearch(int arr[],int target){
        int left = 0;
        int right = arr.length-1;

        while(left <= right){
            int mid = left + (right-left)/2;

            if(arr[mid] == target){
                return mid;  //element found
            }else if(arr[mid] < target){
                left = mid + 1;  //search right half
            }else{
                right = mid - 1;
            }
        }
        return -1; //element not found
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int arr[] = {1,5,9,14,21,67,78,90};
        System.out.print("Enter the value of target element:");
        int target = sc.nextInt();

        int result = binarySearch(arr,target);

        if(result != -1){
            System.out.print("Element is found in index");
        }else{
            System.out.print("Element is not found in index");
        }

        sc.close();
    }
}
