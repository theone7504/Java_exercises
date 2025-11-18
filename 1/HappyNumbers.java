public class HappyNumbers {

    public static boolean isHappy(int n) {
    int[] sums = new int[1000]; 
    int sumsCount = 0; // Tracks number of sums stored
    while (n != 1) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += (digit * digit);
            n /= 10;
        }
        // Check for cycle by searching array
        for (int i = 0; i < sumsCount; i++) {
            if (sums[i] == sum) { 
                return false;// Cycle detected
            }
        }
        if (sumsCount < sums.length) {
            sums[sumsCount++] = sum;
        } else {
            // Array is full, assume cycle (rare case)
            return false;
        }
        n = sum;
    }
    return true;
}
/* 
    // Method to check if a number is happy
    public static boolean isHappy(int n) {
        int sum = 0;
        while(n > 0){
            int digit = n%10;
            sum += (digit*digit);
            n /= 10;
        }
        if (sum == 1)
        {
            return true;
        }
        else
        {
            if (sum == n || sum == 4) { // common infinite cycles for non-happy numbers
                //assuming All non-happy numbers eventually enter a cycle or diverge to a KNOWN MENTIONED cycle (like 4’s cycle), which is not neccesiary the case :( 
                return false;
            }
            return isHappy(sum);
        }

    }
*/

    public static int nextHappyNumber(int n) {
        while (!isHappy(n)) {
            n++;
        }
        return n;
    }


    public static void main(String[] args) {

        int testNumber = 209;
         System.out.println("Is " + testNumber + " happy? " + isHappy(testNumber));


        int startNumber = 123;
        System.out.println("Next happy number >= " + startNumber + " is " + nextHappyNumber(startNumber));
        
    }
}
