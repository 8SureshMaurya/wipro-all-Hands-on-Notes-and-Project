import java.util.Scanner;

public class EvenOddArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = input.nextInt();
        int[] arr = new int[size];

        // Taking input from the user
        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < size; i++) {
            arr[i] = input.nextInt();
        }

        // Rearranging the array
        int[] result = new int[size];
        int evenIndex = 0;
        int oddIndex = size - 1;
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 == 0) {
                result[evenIndex] = arr[i];
                evenIndex++;
            } else {
                result[oddIndex] = arr[i];
                oddIndex--;
            }
        }

        // Printing the result
        System.out.print("The rearranged array is: ");
        for (int i = 0; i < size; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
