import java.util.Arrays;
import java.util.Scanner;

public class SortArray {
   public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);

      // initialize an array
      System.out.print("Enter the size of the array: ");
      int n = scanner.nextInt();
      int[] arr = new int[n];
      System.out.print("Enter the elements of the array: ");
      for (int i = 0; i < n; i++) {
         arr[i] = scanner.nextInt();
      }

      // sort the array
      Arrays.sort(arr);

      // print the sorted array
      System.out.print("The sorted array is: ");
      for (int i = 0; i < n; i++) {
         System.out.print(arr[i] + " ");
      }
   }
}
