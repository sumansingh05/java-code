public class Main{
    public static void main(String[] args){
        int N = 5;
        int i,j;

        for(i = 0;i<=N;i++){
            for(j=0;j<i;j++){
                System.out.println();
            }

            for(j=9-2*i;j>=5;j--){
                System.out.println();
            }
        }
    }
}