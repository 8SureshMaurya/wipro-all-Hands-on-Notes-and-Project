import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 6) {
                flag = true;
            }
            if (!flag) {
                sum += arr[i];
            }
            if (arr[i] == 7 && flag) {
                flag = false;
            }
        }
        System.out.println("Sum of the array elements after ignoring numbers between 6 and 7: " + sum);
    }
}
