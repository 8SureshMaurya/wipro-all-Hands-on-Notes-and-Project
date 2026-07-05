import java.util.Scanner;
public class input_from_the_user {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the size of array: ");
    int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        // check if every element is a 1 or a 4
        boolean flag = true;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 1 && arr[i] != 4) {
                flag = false;
                break;
            }
        }
        
        // print the result
        if (flag) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }
}