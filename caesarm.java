import java.util.Scanner;

class caesarm {
    public String Encrypt(int shift, String line) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < line.length(); i++) {
            int offset = ((int) line.charAt(i) + shift) % 256;
            result.append((char) offset);
        }
        return result.toString();
    }

    public String Decrypt(int shift, String line) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < line.length(); i++) {
            int offset = ((int) line.charAt(i) - shift) % 256;
            if (offset < 0) offset += 256;
            result.append((char) offset);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        caesarm b = new caesarm();
        Scanner sc = new Scanner(System.in);

        System.out.println("Menu:\n1: Encryption\n2: Decryption");
        int choice = sc.nextInt();

        System.out.println("Enter the shift:");
        int shift = sc.nextInt();

        sc.nextLine(); // consume newline left by nextInt()

        System.out.println("Enter the line:");
        String line = sc.nextLine();

        System.out.println("Result:");
        switch (choice) {
            case 1:
                System.out.println(b.Encrypt(shift, line));
                break;
            case 2:
                System.out.println(b.Decrypt(shift, line));
                break;
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
