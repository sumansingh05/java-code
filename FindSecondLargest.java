public class FindSecondLargest {
     public static void main(String[] args){

        int arr[] = {1,10,12,25,23,63,34,57};
        int largest = 0;

        //find largest
        for(int i=0;i<arr.length;i++){
            if(largest < arr[i]){
                largest = arr[i];
            }           

        }
        int secondLargest = 0;
        
        //find second largest
        for(int i=0;i<arr.length;i++){
            if(secondLargest < arr[i]  &&  arr[i] != largest){
                secondLargest = arr[i];
            }
        }
        System.out.println(secondLargest);

    }
}
