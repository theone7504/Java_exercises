mult(x, y) =
  if y = 0 then 0
  else x + mult(x, y - 1)
  fi

  Prove by induction that mult(x,y) = x * y for y >= 0

at y = 0 the function just returns zero

else:

mult(x,y+1) = x + mult(x,(y+1) - 1) = x + mult(x,y)

assuming it is correct the follwing should hold

 x + mult(x,y) = x + (x*y)
 = x(1+y)

 sense the step from y to y+1 holds true and the base case is valid, the function mult(x, y) is correct for all y >= 0

