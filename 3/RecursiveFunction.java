

/**************************************
in diesem Kommentar bitte Antwort zu Teil 1) einfuegen
# Algorithm: f(x,y)
# Input: x,y integer
# Output: ?
if y = 0 then x
else f(x-1, y-1)
fi

the function keeps subratcting 1 from both x and y untill y reaches 0 then it returns x
f(1,2) -> f(0,1) -> f(-1,0) -> -1

so this is a function to calculate x - y .
so the base case is when y = 0, however if we started with a negative value for y the function will not terminate logically, it will technically terminate due to integer overflow and even the result should be accurate or the program will exit if it run out of stack memory due to recursive calling. 
f(4,-3) -> f(3,-4) -> f(2,-5) -> f(1,-6).... and theoritically y will never reach zero instead it is approaching negative infinity.
***********************************************/
public class RecursiveFunction {


    public static int rec(int x, int y) {
        if (y == 0) {
            return x;
        } else if (y > 0) {
            // y is positive move towards 0
            return rec(x - 1, y - 1);
        } else {
            // y is negative move towards 0
            return rec(x + 1, y + 1);
        }
    }

    public static int iter(int x, int y) {
        while (y != 0) {
            if (y > 0) {
                x--;
                y--;
            } else {
                x++;
                y++;
            }
        }
        return x;
    }
  
   public static void main(String[] args) {
    System.out.println(iter(-1,2));
    System.out.println(rec(-1, 2));

   }
}