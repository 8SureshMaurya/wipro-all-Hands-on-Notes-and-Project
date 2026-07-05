import java.util.Scanner;

public class alphabet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = scanner.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            ch = Character.toUpperCase(ch);
            System.out.println(ch + "->" + Character.toLowerCase(ch));
        } else if (ch >= 'A' && ch <= 'Z') {
            ch = Character.toLowerCase(ch);
            System.out.println(ch + "->" + Character.toUpperCase(ch));
        } else {
            System.out.println("Invalid input");
        }
    }
}
