import java.util.Scanner;
public class palindrome {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int num = input.nextInt();
    int originalNum = num;
    int reverseNum = 0;

    while (num != 0) {
      int remainder = num % 10;
      reverseNum = reverseNum * 10 + remainder;
      num = num / 10;
    }

    if (originalNum == reverseNum) {
      System.out.println(originalNum + " is a palindrome number.");
    } else {
      System.out.println(originalNum + " is not a palindrome number.");
    }
  }
}
