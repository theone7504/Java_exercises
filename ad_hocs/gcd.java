public class gcd{
    public static int GCD(int x, int y){
        if(x == 0){
            return y;
        }
        else if(y<x){
            return GCD(y,x);
        }
        else{
            return GCD(x,y-x);
        }
    }
    public static void main(String[] args){ 
        System.out.println(GCD(4,28));
    }
}