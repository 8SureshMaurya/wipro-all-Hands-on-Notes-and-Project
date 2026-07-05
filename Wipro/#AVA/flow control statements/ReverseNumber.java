import java.util.Scanner;

public class ReverseNumber {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int num = input.nextInt();
    int reverseNum = 0;

    while (num != 0) {
      int remainder = num % 10;
      reverseNum = reverseNum * 10 + remainder;
      num = num / 10;
    }

    System.out.println("The reverse of the number is: " + reverseNum);
  }
}
