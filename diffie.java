import java.math.BigInteger;
import java.util.Scanner;

class DiffieBig {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of x & y");
        BigInteger x = sc.nextBigInteger();
        BigInteger y = sc.nextBigInteger();

        System.out.println("Enter a Prime no. n");
        BigInteger n = sc.nextBigInteger();

        System.out.println("Enter Primitive Root g");
        BigInteger g = sc.nextBigInteger();

        BigInteger A = g.modPow(x, n); // A = g^x % n
        BigInteger B = g.modPow(y, n); // B = g^y % n

        BigInteger Ka = B.modPow(x, n); // Shared key for user A
        BigInteger Kb = A.modPow(y, n); // Shared key for user B

        if (Ka.equals(Kb)) {
            System.out.println("Transmission successful");
        } else {
            System.out.println("Transmission failed");
        }
    }
}
