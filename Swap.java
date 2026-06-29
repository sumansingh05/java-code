import java.util.Scanner;
public class Swap {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x:");
        int x = sc.nextInt();

        System.out.print("Enter value of y:");
        int y = sc.nextInt();

        x = x+y;
        y = x-y;
        x = x-y;

        System.out.println("New Value of x is " + x);
        System.out.print("New Value of y is " + y);

        sc.close();
    }
    
}
