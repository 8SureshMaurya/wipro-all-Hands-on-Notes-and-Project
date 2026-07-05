import java.util.Scanner;
public class nonnegative {
    public static void main(String[] args) {
        // create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        // prompt the user for input
        System.out.print("Enter the first non-negative integer: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Enter the second non-negative integer: ");
        int num2 = scanner.nextInt();
        
        // check if the two numbers have the same last digit
        boolean hasSameLastDigit = (num1 % 10 == num2 % 10);
        
        // print the result
        System.out.println(hasSameLastDigit);
        
        // close the scanner
        scanner.close();
    }
}
