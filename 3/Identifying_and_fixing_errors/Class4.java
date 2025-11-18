class Class4 {

    public static int fib(int n) {// the function should return something the result presumably but it returns nothing
        int result = 0;
        if (n < 2) {
            result = n;
        } else {
            result = fib(n-1) + fib(n-2);
        }
        return result;
    }
    
    public static void main(String[] args) {
        fib(1);
        //this is syntactically correct but it will not output any thing..
    }
}