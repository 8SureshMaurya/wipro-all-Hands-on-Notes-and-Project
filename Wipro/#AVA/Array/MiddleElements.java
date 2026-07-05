import java.util.Scanner;

public class MiddleElements {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    int[] a = new int[3];
    int[] b = new int[3];

    // Input array a
    System.out.println("Enter three integers for array a:");
    for (int i = 0; i < 3; i++) {
      a[i] = input.nextInt();
    }

    // Input array b
    System.out.println("Enter three integers for array b:");
    for (int i = 0; i < 3; i++) {
      b[i] = input.nextInt();
    }

    // Calculate and print middle elements
    int[] middleElements = new int[2];
    middleElements[0] = a[1];
    middleElements[1] = b[1];
    System.out.println("The middle elements of the two arrays are:");
    for (int i = 0; i < 2; i++) {
      System.out.print(middleElements[i] + " ");
    }
  }
}
