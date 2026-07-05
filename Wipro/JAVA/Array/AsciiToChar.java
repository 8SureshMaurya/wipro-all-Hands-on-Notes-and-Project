public class AsciiToChar {
    public static void main(String[] args) {
        int[] asciiArr = { 65, 66, 67, 68, 69 }; // Initialize the array with ASCII values
        for (int i = 0; i < asciiArr.length; i++) {
            char c = (char) asciiArr[i]; // Convert ASCII value to char
            System.out.print(c + " "); // Print the character value
        }
    }
}
