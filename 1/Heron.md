## 1. Pseudocode Description
INPUT: v (the number to find the cube root of)
       error (the desired precision)

INITIALIZE:
    a ← 1
    b ← 1
    c ← v / (a * b)

WHILE |v - (a³)| > error DO
    a ← (1/3) * (a + b + c)
    b ← a
    c ← v / (a * b)
END WHILE

OUTPUT: "Approximate cube root of v = ", a


## 2. Impelementaion in java (Algorithm cubicroot)
```java
double v = 36; // Example value
double error = 0.0000000000000001; // Desired precision
double a = 1;
double b = 1;
double c = v / (a * b);
          while (Math.abs(v - Math.pow(a, 3)) > error) {
            a = (1.0 / 3.0) * (a + b + c);
            b = a;
            c = v / (a * b);
         }
      System.out.println("Approximate cube root of " + v + " = " + a);
