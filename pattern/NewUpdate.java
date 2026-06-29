import java.util.Scanner;
public class NewUpdate {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows:");
        int r = sc.nextInt();

         System.out.print("Enter number of cols:");
        int c = sc.nextInt();

        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                if(i==0 || i == r-1 || j==0 || j == c-1){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        sc.close();

    }
    
    
}
