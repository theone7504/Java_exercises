import java.math.BigInteger;

public class AckermannFunction {

    /*
     *
     * 
     * 
     * 
     * 
     * 
     * 
     * 
     * 
     */
    public static BigInteger ackermann(BigInteger x, BigInteger y) {
        
        // if y = 0 then 0
        if(y.equals(BigInteger.ZERO)) {
            return BigInteger.ZERO;
        } 
        // else if x = 0 then 2y
        else if(x.equals(BigInteger.ZERO)) {
            return y.multiply(BigInteger.TWO);
        } 
        // else if y = 1 then 2
        else if(y.equals(BigInteger.ONE)) {
            return BigInteger.TWO;
        } 
        // else
        //   Ackermann(x-1, Ackermann(x, y-1))
        else {
            return ackermann(x.subtract(BigInteger.ONE),ackermann(x, y.subtract(BigInteger.ONE)));
        }
    }

    public static void main(String[] args) {
        BigInteger b_1 = new BigInteger("1");
        BigInteger b_2 = new BigInteger("2");
        BigInteger b_3 = new BigInteger("3");
        BigInteger b_4 = new BigInteger("4");
        BigInteger b_10 = new BigInteger("10");

        System.out.println("ackermann(1, 10) = "+ackermann(b_1, b_10));
        
        System.out.println("ackermann(2, 4) = "+ackermann(b_2, b_4));
        
        System.out.println("ackermann(3, 3) = "+ ackermann(b_3, b_3));

        //stack overflow!!
        /*System.out.println("ackermann(3, 4) = " + ackermann(new BigInteger("3"), new BigInteger("4")));
        */
        
    }
}