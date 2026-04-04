import java.math.BigInteger;

public class Ack {

    public static BigInteger ackermann(BigInteger x, BigInteger y) {
        
        // If y is 0, the result is 0.
        if (y.equals(BigInteger.ZERO)) {
            return BigInteger.ZERO;
        } 
        
        // If y is 1, the result is just 2.
        else if (y.equals(BigInteger.ONE)) {
            return BigInteger.TWO;
        } 
        //(2 * y)
        else if (x.equals(BigInteger.ZERO)) {
            return y.multiply(BigInteger.TWO);
        } 
        
        //Exponentiation (2 to the power of y)
        else if (x.equals(BigInteger.ONE)) {
            // We recurse down to Level 0 to do the doubling
            return ackermann(BigInteger.ZERO, ackermann(BigInteger.ONE, y.subtract(BigInteger.ONE)));
        }
        
        // Power Towers
        // This creates the stack overflow if numbers get too big
        else {
            return ackermann(x.subtract(BigInteger.ONE), ackermann(x, y.subtract(BigInteger.ONE)));
        }
    }

    public static void main(String[] args) {
        System.out.println("A(0,5) = " + ackermann(BigInteger.ZERO, BigInteger.valueOf(5)));
        BigInteger level = BigInteger.valueOf(2);
        BigInteger height = BigInteger.valueOf(4);
        System.out.println("A(2,4) = " + ackermann(level, height));
    }
}