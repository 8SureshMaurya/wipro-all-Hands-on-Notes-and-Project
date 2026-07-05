import java.util.*;
public class maximumandminimum {
            public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the size of the array: ");
            int size = scanner.nextInt();
            int[] arr = new int[size];
            
            System.out.println("Enter the elements of the array:");
            for (int i = 0; i < size; i++) {
                arr[i] = scanner.nextInt();
            }
            
            int largest1 = Integer.MIN_VALUE, largest2 = Integer.MIN_VALUE;
            int smallest1 = Integer.MAX_VALUE, smallest2 = Integer.MAX_VALUE;
            
            for (int i = 0; i < size; i++) {
                if (arr[i] > largest1) {
                    largest2 = largest1;
                    largest1 = arr[i];
                } else if (arr[i] > largest2) {
                    largest2 = arr[i];
                }
                
                if (arr[i] < smallest1) {
                    smallest2 = smallest1;
                    smallest1 = arr[i];
                } else if (arr[i] < smallest2) {
                    smallest2 = arr[i];
                }
            }
            
            System.out.println("Largest of 2 numbers: " + largest1 + ", " + largest2);
            System.out.println("Smallest of 2 numbers: " + smallest1 + ", " + smallest2);
        }
    
    }
    