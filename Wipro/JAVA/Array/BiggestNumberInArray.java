import java.util.Scanner;

public class BiggestNumberInArray {

    public static void main(String[] args) {
        
        // Create a 3x3 array and populate it with user input
        int[][] arr = new int[3][3];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 9 integers to fill the array:");
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        
        // Find the biggest number in the array
        int max = arr[0][0];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if(arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        
        // Print the biggest number
        System.out.println("The biggest number in the array is: " + max);
    }

}
