import java.util.Scanner;
public class New {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows:");
        int r = sc.nextInt();

        System.out.print("Enter number of cols:");
        int c = sc.nextInt();

        //outer loop for rows
        for(int i=0;i<r;i++){
            System.out.print("* ");

            //inner loop for columns
            for(int j=0;j<c;j++){
            System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
        
    }
}
