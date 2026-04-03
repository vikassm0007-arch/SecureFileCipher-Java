import java.io.*;
import java.util.Scanner;

public class FileEncryptionDecryption {

    // Method to encrypt text
    public static String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            result.append((char) (c + key));
        }

        return result.toString();
    }

    // Method to decrypt text
    public static String decrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            result.append((char) (c - key));
        }

        return result.toString();
    }

    public static void processFile(String inputFile, String outputFile, int key, boolean isEncrypt) {
        try (
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                String processedLine = isEncrypt ? encrypt(line, key) : decrypt(line, key);
                writer.write(processedLine);
                writer.newLine();
            }

            System.out.println("✅ File processed successfully!");
            System.out.println("📁 Output saved to: " + outputFile);

        } catch (IOException e) {
            System.out.println("❌ Error processing file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== File Encryption/Decryption ===");
        System.out.print("Enter file path: ");
        String inputFile = scanner.nextLine();

        System.out.print("Enter output file name: ");
        String outputFile = scanner.nextLine();

        System.out.print("Enter key (number): ");
        int key = scanner.nextInt();

        System.out.print("Choose (1) Encrypt or (2) Decrypt: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            processFile(inputFile, outputFile, key, true);
        } else if (choice == 2) {
            processFile(inputFile, outputFile, key, false);
        } else {
            System.out.println("❌ Invalid choice!");
        }

        scanner.close();
    }
}