import java.util.Scanner;

public class NumberSystemConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept decimal number from user
        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();

        // Convert to binary
        String binary = Integer.toBinaryString(decimal);

        // Convert to octal
        String octal = Integer.toOctalString(decimal);

        // Convert to hexadecimal
        String hex = Integer.toHexString(decimal).toUpperCase();

        // Display results
        System.out.println("Decimal: " + decimal);
        System.out.println("Binary: " + binary);
        System.out.println("Octal: " + octal);
        System.out.println("Hexadecimal: " + hex);

        sc.close();
    }
}
