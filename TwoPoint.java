import java.util.Scanner;

public class TwoPoint {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int arr[] = {1,2,3,4,5,6,7,8,9};
        System.out.print("Enter target value:");
        int target = sc.nextInt();

        int left = 0;
        int right = arr.length-1;

        while(left < right){
             
            int sum = arr[left] + arr[right];

            if(sum == target){
                System.out.print(arr[left] + " " + arr[right]);
                break;
            }else if(sum < target){
                left++;
            }else{
                right--;
            }
        }
        sc.close();        
    }
}
