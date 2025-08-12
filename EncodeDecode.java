import java.util.Scanner;
public class EncodeDecode {
    // Method to encode the message
    public static String encode(String text, int shift) {
        StringBuilder encoded = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isUpperCase(ch)) {
                char c = (char) (((ch - 'A' + shift) % 26) + 'A');
                encoded.append(c);
            } else if (Character.isLowerCase(ch)) {
                char c = (char) (((ch - 'a' + shift) % 26) + 'a');
                encoded.append(c);
            } else {
                encoded.append(ch); // Keep non-alphabetic characters unchanged
            }
        }
        return encoded.toString();
    }
    // Method to decode the message
    public static String decode(String text, int shift) {
        return encode(text, 26 - (shift % 26)); // Reverse shift using encoding
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\nText Encoder & Decoder Menu");
            System.out.println("1. Encode a message");
            System.out.println("2. Decode a message");
            System.out.println("3. Exit");
            System.out.print("Enter your choice (1-3): ");
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Please enter a number (1-3): ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (choice) {
                case 1:
                    System.out.print("Enter message to encode: ");
                    String messageToEncode = scanner.nextLine();
                    System.out.print("Enter shift value (integer): ");
                    int encodeShift = getValidShift(scanner);
                    String encodedMessage = encode(messageToEncode, encodeShift);
                    System.out.println("Encoded message: " + encodedMessage);
                    break;
                case 2:
                    System.out.print("Enter message to decode: ");
                    String messageToDecode = scanner.nextLine();
                    System.out.print("Enter shift value (integer): ");
                    int decodeShift = getValidShift(scanner);
                    String decodedMessage = decode(messageToDecode, decodeShift);
                    System.out.println("Decoded message: " + decodedMessage);
                    break;
                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 3);
        scanner.close();
    }
    // Method to ensure valid shift value
    private static int getValidShift(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a numeric shift: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}