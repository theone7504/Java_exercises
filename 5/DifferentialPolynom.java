import java.util.Arrays;

public class DifferentialPolynom {
   public static double[] diffPoly(double[] coeffs) {
    // one time differentiate
    // y=x^n, y'=n*x^(n-1)
    //{0,1,2,3} the arr of coeffs..
    // the indecies are the powers...
    double[] sol = new double[coeffs.length-1];
    for(int i = 1; i < coeffs.length; i++){
        double element = coeffs[i] * i;
        sol[i-1] = element;
    }




    return sol;
   }

   public static void main(String[] args) {
    double[] polynomial = {7,5,3};
    double[] solution = diffPoly(polynomial);
    System.out.println("Coefficients: " + Arrays.toString(solution));
			
   }
}