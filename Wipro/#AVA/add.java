// Define a class named add
public class add {
    // Define two instance variables num1 and num2
    int num1;
    int num2;
    // Define a method named add() that adds num1 and num2 and returns the sum
    public int add() {
        return num1 + num2;
    }
    // Define the main method
    public static void main(String[] args) {
        
        // Create an object of the add class using the new keyword
        add obj = new add();
        
        // Set the value of num1 and num2 using the object reference obj
        obj.num1 = 5;
        obj.num2 = 10;
        
        // Call the add() method on the obj object to get the sum of the two numbers
        int sum = obj.add();
        
        // Display the result using the System.out.println() method
        System.out.println("Sum of " + obj.num1 + " and " + obj.num2 + " is " + sum);
    }
}
