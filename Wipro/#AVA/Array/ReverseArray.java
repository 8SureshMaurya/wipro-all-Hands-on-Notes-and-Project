import java.util.Scanner;

public class ReverseArray {

    public static void main(String[] args) {
        
        int[][] arr = new int[2][2];
        
        // Read input from user
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 2x2 array elements:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        // Reverse the array elements
        int temp = arr[0][0];
        arr[0][0] = arr[1][1];
        arr[1][1] = temp;
        temp = arr[0][1];
        arr[0][1] = arr[1][0];
        arr[1][0] = temp;
        
        // Print the reversed array
        System.out.println("Reversed array:");
        for(int i=0; i<2; i++) {
            for(int j=0; j<2; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        
    }

}
