# Algorithm XYZ
# input x, y : int
# output q, r : int

                # Preconditions: x >= 0 and y > 0
                r := x; q := 0;
                while (r >= y)
                do
                # Invariant: 0 <= r and 0 < y and q*y + r = x
                  r := r - y;
                  q := q + 1;
                od
                # Postconditions: 0 <= r < y and q*y + r = x



#Demonstrate the operation using the example x=13 and y=5:

x = 13, y = 5

 (r >= y)  
r := 13; q:=0; | q = 0, r = 13 |  0*5 + 13 = 13 (true)
13 >= 5        | q = 1, r = 8  |  1*5 + 8  = 13 (true)
8  >= 5        | q = 2, r = 3  |  2*5 + 3  = 13 (true)
3  >= 5 (False)| q = 3, r = 3  |  2*5 + 3  = 13 (true)

after termination, q = 2 and r = 3

#Prove the partial correctness of this program.

Partial correctness is proved by showing that if the algorithm starts with valid preconditions and terminates, the post-conditions must be true.


Invariant : 

0 <= r and 0 < y and q*y + r = x

veririfying that the invariant holds before the loop's beggining

 r := x;
 q := 0;

 0*y + x = x and x >= 0 is already a precondition..
 then r >= 0 is satisified
y>0 is also a precondtion
so the invariatnt holds at the start of the loop.

assume:
qy + r = x

(q+1)*y + (r-y) = qy + y + r - y = qy + r = x per assumtion

so the new value still holds the condition true

r > = y, therefore r-y >= 0

this maintains 0 <= r


the loop terminates when r>=y doesnot hold.. which means r < y

qy + r = x and r >= 0 still hold upon exit

so the exit condition r < y and 0 <= r < y
 combined together they satisfy the post-conditions: 0 <= r < y and qy + r = x