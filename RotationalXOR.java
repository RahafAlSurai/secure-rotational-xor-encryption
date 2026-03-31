import java.util.Scanner;

public class RotationalXOR {

    private static final char[] LETTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    private static final String[] BINARY = {
            "00000", "00001", "00010", "00011", "00100", "00101", "00110",
            "00111", "01000", "01001", "01010", "01011", "01100", "01101",
            "01110", "01111", "10000", "10001", "10010", "10011", "10100",
            "10101", "10110", "10111", "11000", "11001"
    };

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== RotationalXOR Encryption Algorithm ===");
        System.out.print("Enter plaintext (letters only): ");
        String plaintext = input.nextLine().trim().toUpperCase().replaceAll("\\s+", "");

        if (!plaintext.matches("[A-Z]+")) {
            System.out.println("Error: plaintext must contain letters A-Z only.");
            return;
        }

        int requiredKeyLength = plaintext.length() * 5;
        System.out.println("Enter a binary key of length " + requiredKeyLength + ":");
        String key = input.nextLine().trim();

        if (!isValidBinaryKey(key, requiredKeyLength)) {
            System.out.println("Error: key must be binary (0/1) and exactly " + requiredKeyLength + " bits long.");
            return;
        }

        String[] binaryBlocks = textToBinaryBlocks(plaintext);
        String ciphertext = encrypt(binaryBlocks, key);
        String decryptedText = decrypt(ciphertext, key);

        System.out.println("\nPlaintext:  " + plaintext);
        System.out.println("Ciphertext: " + ciphertext);
        System.out.println("Decrypted:  " + decryptedText);
    }

    public static String encrypt(String[] binaryBlocks, String key) {
        String[] rotated = rotateLeft(binaryBlocks, 2);
        char[][] xorResult = xorBlocksWithKey(rotated, key);

        StringBuilder ciphertext = new StringBuilder();
        for (char[] row : xorResult) {
            for (char bit : row) {
                ciphertext.append(bit);
            }
        }
        return ciphertext.toString();
    }

    public static String decrypt(String ciphertext, String key) {
        String[] xorBlocks = splitIntoBlocks(ciphertext, 5);
        char[][] charArray = new char[xorBlocks.length][5];

        for (int i = 0; i < xorBlocks.length; i++) {
            charArray[i] = xorBlocks[i].toCharArray();
        }

        int index = 0;
        for (int i = 0; i < charArray.length; i++) {
            for (int j = 0; j < 5; j++) {
                char keyBit = key.charAt(index++);
                charArray[i][j] = (charArray[i][j] == keyBit) ? '0' : '1';
            }
        }

        String[] recoveredRotated = new String[charArray.length];
        for (int i = 0; i < charArray.length; i++) {
            recoveredRotated[i] = new String(charArray[i]);
        }

        String[] originalOrder = rotateRight(recoveredRotated, 2);
        return binaryBlocksToText(originalOrder);
    }

    private static String[] textToBinaryBlocks(String text) {
        String[] result = new String[text.length()];
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            result[i] = BINARY[ch - 'A'];
        }
        return result;
    }

    private static String binaryBlocksToText(String[] blocks) {
        StringBuilder text = new StringBuilder();
        for (String block : blocks) {
            int index = findBinaryIndex(block);
            if (index == -1) {
                throw new IllegalArgumentException("Invalid binary block during decryption: " + block);
            }
            text.append(LETTERS[index]);
        }
        return text.toString();
    }

    private static int findBinaryIndex(String value) {
        for (int i = 0; i < BINARY.length; i++) {
            if (BINARY[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }

    private static String[] rotateLeft(String[] data, int shift) {
        String[] result = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = data[(i + shift) % data.length];
        }
        return result;
    }

    private static String[] rotateRight(String[] data, int shift) {
        String[] result = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = data[(i - shift + data.length) % data.length];
        }
        return result;
    }

    private static char[][] xorBlocksWithKey(String[] blocks, String key) {
        char[][] result = new char[blocks.length][5];
        int keyIndex = 0;

        for (int i = 0; i < blocks.length; i++) {
            char[] bits = blocks[i].toCharArray();
            for (int j = 0; j < 5; j++) {
                char keyBit = key.charAt(keyIndex++);
                result[i][j] = (bits[j] == keyBit) ? '0' : '1';
            }
        }
        return result;
    }

    private static String[] splitIntoBlocks(String input, int blockSize) {
        if (input.length() % blockSize != 0) {
            throw new IllegalArgumentException("Ciphertext length must be divisible by " + blockSize);
        }

        String[] blocks = new String[input.length() / blockSize];
        int index = 0;
        for (int i = 0; i < input.length(); i += blockSize) {
            blocks[index++] = input.substring(i, i + blockSize);
        }
        return blocks;
    }

    private static boolean isValidBinaryKey(String key, int expectedLength) {
        return key.length() == expectedLength && key.matches("[01]+");
    }
}
