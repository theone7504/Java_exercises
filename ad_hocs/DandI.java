import java.util.Arrays;

public class DandI{
    public static double[] diffPoly(double[] coeffs, int n) {
        // one time differentiate
        // y=x^n, y'=n*x^(n-1)
        //{0,1,2,3} the arr of coeffs..
        // the indecies are the powers...
        double[] sol = new double[coeffs.length-1];
        for(int l = 0; l<=n; l++){
        for(int i = 1; i < coeffs.length; i++){
            double element = coeffs[i] * i;
            sol[i-1] = element;
        }
    }
      return sol;
    }


    public static double[] antiderivative(double[] coeffs, double x0, double x1) {
        double[] I = new double[coeffs.length+1];
        I[0] = 1;
        for(int i = 1; i<I.length;i++){
            coeffs[i] = coeffs[i]/(i+1);
        }
        return I;
    }
    public static double intpoly(double[] coeffs, double x0, double x1){
        evalHorner(antiderivative(coeffs, x0, x1), x0);

    }

    public static double evalHorner(double[] a, int x) {
        int n = a.length - 1;
        double f = a[n];
        for (int i = n - 1; i >= 0; i--)
            f = f*x + a[i];
        return f;
    }
   public static void main(String[] args) {
    double[] polynomial = {7,5,3,10};
    double[] solution = diffPoly(polynomial,22);
    System.out.println("Coefficients: " + Arrays.toString(solution));
    System.out.println(intpoly(polynomial, 1, 10));
			
   }

}