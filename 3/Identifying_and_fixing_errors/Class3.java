class Class3 {

    public static int f(int n) {// the function "return type" was void so it can not return!! 
        //also when returning a function you have to include the braces() and the
        //assuming we need to return n as a base case we will return n 
        if (n < 2) {
            return n;

        } else {
            return f(n-1) + f(n-2);
        }
    }
    
    public static void main(String[] args) {
        //print is not included in this class we have to import it or define it..
        //we will call f assuming this was the intent of the err
        //also f take one argumetn...
        System.out.println(f(5));//printing the result assuming this is the desired effect

    }
}