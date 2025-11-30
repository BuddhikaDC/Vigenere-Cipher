import java.util.Scanner;

public class Main {

    // Method to repeat/extend the key to match text length
    private static String generateKey(String text, String key) {
        StringBuilder newKey = new StringBuilder(key);
        while (newKey.length() < text.length()) {
            newKey.append(key);
        }
        return newKey.substring(0, text.length());
    }

    // Encryption method
    public static String encrypt(String plaintext, String key) {
        key = generateKey(plaintext, key);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < plaintext.length(); i++) {
            char p = plaintext.charAt(i);
            char k = key.charAt(i);

            if (Character.isLetter(p)) {
                char base = Character.isUpperCase(p) ? 'A' : 'a';
                char baseKey = Character.isUpperCase(k) ? 'A' : 'a';

                int shifted = (p - base + (k - baseKey)) % 26;
                result.append((char) (base + shifted));
            } else {
                result.append(p); // Keep symbols unchanged
            }
        }
        return result.toString();
    }

    // Decryption method
    public static String decrypt(String ciphertext, String key) {
        key = generateKey(ciphertext, key);
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < ciphertext.length(); i++) {
            char c = ciphertext.charAt(i);
            char k = key.charAt(i);

            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                char baseKey = Character.isUpperCase(k) ? 'A' : 'a';

                int shifted = (c - base - (k - baseKey) + 26) % 26;
                result.append((char) (base + shifted));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter key: ");
        String key = sc.nextLine();

        System.out.println("Choose option: ");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt");
        System.out.print("Enter choice (1/2): ");
        int choice = sc.nextInt();

        String result;

        if (choice == 1) {
            result = encrypt(text, key);
            System.out.println("Encrypted Text: " + result);
        } else if (choice == 2) {
            result = decrypt(text, key);
            System.out.println("Decrypted Text: " + result);
        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
