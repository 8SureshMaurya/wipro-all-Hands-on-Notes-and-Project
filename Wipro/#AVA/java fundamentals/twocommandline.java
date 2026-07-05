import java.util.Scanner;
public class twocommandline {
      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first argument: ");
        String arg1 = scanner.nextLine();
        System.out.println("Enter the second argument: ");
        String arg2 = scanner.nextLine();
    
        System.out.println(arg1 + " Technologies " + arg2);
        scanner.close();
      }
    }
    