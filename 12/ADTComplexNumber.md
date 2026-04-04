# ADT ComplexNumber

## Import
Real

## Sorts
Complex

## Operations
create: Real x Real -> Complex
add:    Complex x Complex -> Complex
mult:   Complex x Complex -> Complex
abs:    Complex -> Real

## Axioms
# For all real numbers a, b, c, d:


add(create(a, b), create(c, d)) = create(a + c, b + d)


mult(create(a, b), create(c, d)) = create(a * c - b * d, a * d + b * c)


abs(create(a, b)) = sqrt(a * a + b * b)