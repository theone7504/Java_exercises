import java.util.Arrays;

public class Polynomial {
    private int degree;
    private double[] coeffs;

    public Polynomial(double[] c) {
        int tempDegree = c.length - 1;
        while (tempDegree > 0 && c[tempDegree] == 0) {
            tempDegree--;
        }
        
        this.degree = tempDegree;
        this.coeffs = Arrays.copyOf(c, this.degree + 1);
    }

    public int getDegree(){
        return this.degree;
    }

    public double[] getAllCoefficients(){
        return Arrays.copyOf(this.coeffs, this.coeffs.length);
    }

    public double getCoefficient(int i){
        if (i < 0 || i > this.degree) {// just in case
            return 0.0;
        }
        return this.coeffs[i];
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = degree; i >= 0; i--) {
            double c = coeffs[i];

            if (c == 0 && degree > 0) continue;

            if (c > 0 && i < degree) sb.append(" +");
            else sb.append(" ");

            sb.append(c);

            if (i == 1) {
                sb.append("x");
            } else if (i > 1) {
                sb.append("x^").append(i);
            }
        }
        return sb.toString().trim();
    }

    public double evaluate(double x) {
        double result = 0;
        for (int i = degree; i >= 0; i--) {
            result = result * x + coeffs[i];
        }
        return result;
    }

    public Polynomial differentiate() {
        if (degree == 0) {
            return new Polynomial(new double[]{0});
        }

        double[] newCoeffs = new double[degree];

        for (int i = 0; i < degree; i++) {
            newCoeffs[i] = coeffs[i+1] * (i+1);
        }

        return new Polynomial(newCoeffs);
    }

    public static void main(String[] args) {
        double[] c = {3.0, -8.0, 0.0};
        Polynomial p = new Polynomial(c);

        System.out.println("Polynomial: " + p.toString());
        System.out.println("Degree: " + p.getDegree());
        System.out.println("Value at x=2: " + p.evaluate(2));

        Polynomial deriv = p.differentiate();
        System.out.println("Derivative: " + deriv.toString());
    }
}