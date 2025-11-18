public class HornerSchema {
//---------------------------------------------------------------------------//
  public static double evalSimple(double[] a, double x) {
    /*here we are multiplicating x*x i times for each value of i and multiply each x_power_i with the coefficient a power i
    so n times multiplications for the coeffecients plus the summtion of n ie if n = 5 -> 5 + 5 + 4 + 3 + 2 + 1 = 20
    */
    double y = 0;
    for(int i = 0; i<a.length;i++){
      double x_to_the_power_of_i = 1;
      for(int j = 0; j<=i; j++){
        if (j==0) continue;
        x_to_the_power_of_i *= x;
      }
      y += a[i]*x_to_the_power_of_i;
    }
    return y;
  }

//---------------------------------------------------------------------------//
  public static double evalHorner(double[] a, double x) { // this method does exactly n multiplications
    double y = a[a.length-1];
    for(int i=a.length - 2; i>=0 ; i--){
      y = y*x + a[i];
    }
    return y;
  }

//---------------------------------------------------------------------------

  public static double evalHornerRec(double[] a, double x) {

if (a.length == 1 ) {//not the copied array
return a[0];
}

//create the rest_array
double[] rest = new double[a.length - 1];
System.arraycopy(a, 1, rest, 0, rest.length);

return a[0] + x * evalHornerRec(rest, x); //f(x)*x + an
}
  public static void main (String args[]) {
    double[] as = {1,2,2};
    System.out.println(evalSimple(as,100.0));
    System.out.println(evalHorner(as, 100.0));
    System.out.println(evalHornerRec(as, 100.0));
  }
}
