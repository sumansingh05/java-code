// sort 0s, 1s, 2s
// Input: [2,0,2,1,1,0]
// Output: [0,0,1,1,2,2]
import java.util.Arrays;
public class TwoPointer {
    public static void main(String[] args) {
        int[] arr = {2,0,2,1,1,0};

        int low = 0, mid = 0, high = arr.length-1;

        while(mid <= 0){
            if(arr[mid] == 0){
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;

                low++;
                mid++;
            }
            else if(arr[mid] == 1){
                mid++;
            }
            else{
                int temp = arr[mid];
                
            }
        }
    }
}
