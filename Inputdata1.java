package Basics;
import java.util.Scanner;

public class Inputdata1 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        // Byte input
        System.out.print("Enter a byte value: ");
        byte byteVal = scanner.nextByte();
        // Short input
        System.out.print("Enter a short value: ");
        short shortVal = scanner.nextShort();
        // Int input
        System.out.print("Enter an int value: ");
        int intVal = scanner.nextInt();
        // Long input
        System.out.print("Enter a long value: ");
        long longVal = scanner.nextLong();
        // Float input
        System.out.print("Enter a float value: ");
        float floatVal = scanner.nextFloat();
        // Double input
        System.out.print("Enter a double value: ");
        double doubleVal = scanner.nextDouble();
        // Boolean input
        System.out.print("Enter a boolean value (true/false): ");
        boolean booleanVal = scanner.nextBoolean();
        // Consume leftover newline
        scanner.nextLine();
        // Character input
        System.out.print("Enter a single character: ");
        char charVal = scanner.nextLine().charAt(0);
        // String (one word)
        System.out.print("Enter a single word: ");
        String stringOneWord = scanner.next();
        // Consume leftover newline
        scanner.nextLine();
        // String (multiple words)
        System.out.print("Enter a sentence (multiple words): ");
        String stringMultipleWords = scanner.nextLine();
        // Print all inputs
        System.out.println("\n--- User Input Summary ---");
        System.out.println("Byte: " + byteVal);
        System.out.println("Short: " + shortVal);
        System.out.println("Int: " + intVal);
        System.out.println("Long: " + longVal);
        System.out.println("Float: " + floatVal);
        System.out.println("Double: " + doubleVal);
        System.out.println("Boolean: " + booleanVal);
        System.out.println("Character: " + charVal);
        System.out.println("Single Word String: " + stringOneWord);
        System.out.println("Multiple Word String: " + stringMultipleWords);
        scanner.close();
    }
}