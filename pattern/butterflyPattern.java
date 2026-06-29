import java.util.Scanner;

public class butterflyPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n:");
        int n = sc.nextInt();

        //for upper half of the butterfly
        for(int i=1;i<=n;i++){
            //first set of star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //for space
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            //second set of star
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
            //first set of star
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            //for space
            for(int k=1;k<=2*(n-i);k++){
                System.out.print(" ");
            }
            //second set of star
            for(int l=1;l<=i;l++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
