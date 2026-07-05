import java.util.Scanner;

public class SumOfDigits {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int num = input.nextInt();
    int sum = 0;

    for (int temp = num; temp != 0; temp /= 10) {
      int digit = temp % 10;
      sum += digit;
    }

    System.out.println("The sum of the digits of the number is: " + sum);
  }
}
