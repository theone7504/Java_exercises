public class RationalNumber implements Comparable<RationalNumber> {

    private int num = 0;
    private int denom = 1;

    public RationalNumber() {
    }

    public RationalNumber(int n, int d) {
        if (d == 0) {
            System.err.println("Denominator cannot be zero");
            throw new IllegalArgumentException("Denominator cannot be zero");
        }

        if (d < 0) {
            n = -n;
            d = -d;
        }

        int commonDivisor = gcd(Math.abs(n), Math.abs(d));

        this.num = n / commonDivisor;
        this.denom = d / commonDivisor;
    }

    public int getNum() {
        return this.num;
    }

    public int getDenom() {
        return this.denom;
    }

    public int compareTo(RationalNumber n) {
        long lhs = (long) this.num * n.denom;
        long rhs = (long) this.denom * n.num;

        return Long.compare(lhs, rhs);
    }

    public RationalNumber add(RationalNumber r) {
        int newNum = (this.num * r.denom) + (this.denom * r.num);
        int newDenom = this.denom * r.denom;

        return new RationalNumber(newNum, newDenom);
    }

    public RationalNumber div(RationalNumber r) {
        int newNum = this.num * r.denom;
        int newDenom = this.denom * r.num;

        return new RationalNumber(newNum, newDenom);
    }

    public String toString() {
        if (denom == 1) {
            return String.valueOf(num);
        }
        return num + "/" + denom;
    }

    private int gcd(int a, int b) {
        if (a == 0) return b;

        if (b == 0) return a;

        if (a == b) return a;

        if (a > b) {
            return gcd(a - b, b);
        } 
        else {
            return gcd(a, b - a);
        }
    }

    public static void main(String[] args) {
        RationalNumber r1 = new RationalNumber(2, 4);
        System.out.println(r1);

        RationalNumber r2 = new RationalNumber(10, -5);
        System.out.println(r2);

        RationalNumber r3 = r1.add(r2);
        System.out.println(r3);

        RationalNumber r4 = new RationalNumber(1, 2);
        RationalNumber r5 = new RationalNumber(1, 3);
        System.out.println(r4.div(r5));
    }
}