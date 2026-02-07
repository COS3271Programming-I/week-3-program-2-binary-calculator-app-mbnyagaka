import java.util.Scanner;

public class BinaryCalculatorApp {

    private static String to16BitBinary(int value) {
        String binary = Integer.toBinaryString(value);

        if (binary.length() > 16) {
            binary = binary.substring(binary.length() - 16);
        } else {
            while (binary.length() < 16) {
                binary = "0" + binary;
            }
        }
        return binary;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter x (16-bit binary): ");
        String xStr = input.nextLine();

        System.out.print("Enter y (16-bit binary): ");
        String yStr = input.nextLine();

        // Convert binary strings to integers
        int x = Integer.parseInt(xStr, 2);
        int y = Integer.parseInt(yStr, 2);

        System.out.println("\nResults (16-bit binary):");
        System.out.println("x + y = " + to16BitBinary(x + y));
        System.out.println("x - y = " + to16BitBinary(x - y));
        System.out.println("x * y = " + to16BitBinary(x * y));

        if (y == 0) {
            System.out.println("x / y = undefined (division by zero)");
        } else {
            System.out.println("x / y = " + to16BitBinary(x / y));
        }

        input.close();
    }
}
