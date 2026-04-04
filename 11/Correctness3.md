POW:
  var W,X,Y,Z :int;
  input X,Y;
  Z := 1;
  W := Y;
  while W != 0 do
    Z := Z * X;
    W := W - 1;
  od;
  output Z;


  1. Show that POW is partially correct with respect to the - precondition Y >= 0 -postcondition Z = X^Y - loop invariant P:X^Y = Z * X^W

to prove partiall correctness we need to show that the invariant is satisfied before entering the loop and iterations with the loop condtion and finally after exiting the loop (the loop condition is not satisfied)

right before entering the loop:
Z := 1;
W := Y;

P -> x^y = 1 * x^y -> xy = xy so the invariant holds

inside the loop
B( W != 0) and P(X^Y = Z * X^W) must be satisfied .. (P ^ B) body (P)
X^Y = Z * X^W
new z = z*x
new w = w - 1
X^Y = Z*X * X^(W-1) = z*x  so the invariant still holds

after the loop (W = 0)

X^Y = Z * X^W = X^Y = Z * X^0 = z -> z = x^y
so the invariant leads us to the post condition...

2. What additional property would have to be shown to prove total correctness with respect to the pre- and postcondition? Name this property! No proof is necessary.

The additional property is termination. To prove total correctness, you must show that the algorithm terminates whenever the pre-condition applies.
for that W has to be a positive value and we would prove it is always decreasing with iterations till it hits zero and our loop terminaates then.






pow(x,y) = 
  if y = 0 
    then 1
    else mult(pow(x,pred(y)),x)
  fi


  with mult(x,y) = x*y and pred(x) = x-1.

1. Show by means of a complete induction that pow(x,y) = x ^ y applies for y >= 0!

let's start with the base case..
at y = 0
mathematically x^0 = 1
our algorithm returns 1 when y = 0, so the function holds true..

for all Ys in this range y>=0 the function should hold true we already proved 0

so for n in the range 0 < n < y pow(x,n) should return x^n

assume that it holds true for y+1 ( pow(x,y+1) = x^(y+1) )

pow(x,y+1) = mult(pow(x,y),x) = mult(x^y , x)= x * (x^y) = x^(y+1)

so it holds true


2. Use this example to briefly explain the term partial function!

A partial function is a function that is not defined for every possible input value of its domain or data type here not all integers would terminate, that's why there is a condition y >= 0.
if y is negative pred(y) would always drift farther from the base case y = 0 and the algorith would never terminate.

Because the function provides a valid result for some integers y >= 0 but fails to terminate for others y < 0, it is a partial function on the set of integers. a total function would provide a valid result for all integers.