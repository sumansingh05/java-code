public class SecondLargest {
    public static void main(String[] args){

        int arr[] = {1,10,12,25,23,63,34,57,59,15,51,78,18,81,99};
        int largest = 0;

        
        for(int i=0;i<arr.length;i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
            

        }
        largest = 0;

        int secondLargest = 0;
        for(int i=0;i<arr.length;i++){
            if(secondLargest < arr[i]){
                secondLargest = arr[i];
            }
            


        }
        System.out.println(secondLargest);

    }
}
