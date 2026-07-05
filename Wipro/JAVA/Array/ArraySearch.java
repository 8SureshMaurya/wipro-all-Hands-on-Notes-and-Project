import java.util.Scanner;

public class ArraySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get the size of the array from the user
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        // Initialize the array with user input
        int[] arr = new int[size];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Get the search element from the user
        System.out.print("Enter the search element: ");
        int search = sc.nextInt();

        // Search for the element in the array
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (arr[i] == search) {
                index = i;
                break;
            }
        }

        // Print the result
        if (index == -1) {
            System.out.println("-1");
        } else {
            System.out.println(index);
        }

        sc.close();
    }
}
