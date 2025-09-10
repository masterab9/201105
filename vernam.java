import java.lang.Math;

public class vernam {
    public static void main(String args[]) {
        String str = new String("Mohit");
        char[] arText = str.toCharArray();
        String cipher = new String("Hello");
        char[] arCipher = cipher.toCharArray();
        char[] encoded = new char[5];
        
        System.out.println("Encoded to be..");
        for(int i=0; i<arText.length; i++) {
            encoded[i] = (char)(arText[i] ^ arCipher[i]);
            System.out.println(encoded[i]);
        }
        
        System.out.println("\\nDecoded to be..");
        for(int i=0; i<encoded.length; i++) {
            char tem = (char)(encoded[i] ^ arCipher[i]);
            System.out.println(tem);
        }
    }
}