public class Duplicate {
   
    public static void main(String[] args){

        int arr[] = {1,1,2,2,2,3,4,5,5,5,5,7,8,8,9};

        // int left = 0;
        // int right = arr.length-1;
        
        for(int i=0;i<arr.length;i++){

            boolean isDuplicate = false;

            for(int j=0;j<i;j++){
                if(arr[i] == arr[j]){
                    isDuplicate = true;
                    break;
                }
            }
            if(!isDuplicate){
                System.out.print(arr[i] + " ");
            }
        }
    }
}


