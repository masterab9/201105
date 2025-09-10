public class rail {
    public static void main(String[] args) {
        String pt = "Hello Mohit";
        int l = pt.length();
        int f = 0;

        // Make length even by adding a dummy character if needed
        if (l % 2 != 0) {
            pt = pt + "x";
            f=1;
        }

        String ct = "";

        // Take even-index characters first
        for (int i = 0; i < pt.length(); i += 2) {
            ct = ct + pt.charAt(i);
        }

        // Then take odd-index characters
        for (int i = 1; i < pt.length(); i += 2) {
            ct = ct + pt.charAt(i);
        }

        System.out.println("Cipher Text: " + ct);

        // Decryption
        pt = "";
        for (int i = 0; i < ct.length() / 2; i++) {
            pt = pt + ct.charAt(i);
            pt = pt + ct.charAt(i + (ct.length() / 2));
        }

        if(f==1){
            pt = pt.substring(0, pt.length() - 1);
        }

        System.out.println("Plain Text (Decrypted): " + pt);
    }
}
