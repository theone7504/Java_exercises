## Given a fact and a rule of a deductive algorithm (for natural numbers  X and Y ) as follows:

   f(0,1) mathematically { f(0) = 1 } 
   ### base case
   X>0 AND f(X-1,Y) -> f(X,2*Y) mathematically { f(x) = 2*(x-1) } 
   ### the previous number multiplied by 2
   The pattern would be something like:
   [(0,1),(1,2),(2,4),(3,8),(4,16).... ( f(n), 2*f(n-1) ) ]
   f(n) = 2^(n)
What are the results of the queries:
f(X,64)?
{
we need to find the power of 2 that equals 64 ...
or mathematically log(64) base 2 
X = 6
}
f(X,67)?
{
no real solution mathematicaly, not in the pattern algorithmically
}
f(3,Y)?{
 2 power 3 equals 8 or we could look at the recursive calls or the pattern
 Y = 8
}
What relation does this deductive algorithm describe for natural numbers X and Y 

y = 2 power x
