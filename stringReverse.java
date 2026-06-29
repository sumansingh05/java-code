import java.util.Scanner;
public class stringReverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string:");
        String st = sc.nextLine();

        String reverseString = "";
        for(int i=st.length()-1;i>=0;i--){
            reverseString = reverseString + st.charAt(i);
        }
        System.out.println("Original String is " + st);
        System.out.println("Reverse String is " + reverseString);
    }
}
