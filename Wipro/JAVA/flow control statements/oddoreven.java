import java.util.Scanner;
public class oddoreven {
    public static void main(String[] args) {
    Scanner sca= new Scanner(System.in);
    System.out.print("Enter a number: ");
    int number = sca.nextInt();
    if (number % 2 == 0) {
        System.out.println(number + " is even");
    } else {
        System.out.println(number + " is odd");
    }
}
}
