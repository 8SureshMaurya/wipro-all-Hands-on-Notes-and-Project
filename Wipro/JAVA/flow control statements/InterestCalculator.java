import java.util.Scanner;

public class InterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter gender (Male or Female): ");
        String gender = sc.next();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        double interest = 0.0;
        if (gender.equalsIgnoreCase("female")) {
            if (age >= 1 && age <= 58) {
                interest = 8.2;
            } else if (age > 58 && age <= 100) {
                interest = 9.2;
            }
        } else if (gender.equalsIgnoreCase("male")) {
            if (age >= 1 && age <= 58) {
                interest = 8.4;
            } else if (age > 58 && age <= 100) {
                interest = 10.5;
            }
        }
        if (interest == 0.0) {
            System.out.println("Invalid input");
        } else {
            System.out.println("Percentage of interest: " + interest + "%");
        }
    }
}
