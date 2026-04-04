type Nat
import Bool

operators
    0: -> Nat               -- constructor
    suc: Nat -> Nat         -- constructor, successor
    add: Nat x Nat -> Nat   -- addition
    =*: Nat x Nat -> Bool   -- equality relation
    >: Nat x Nat -> Bool    -- comparison

    pred: Nat -> Nat            -- predecessor
    sub: Nat x Nat -> Nat       -- subtraction
    mult: Nat x Nat -> Nat      -- multiplication
    div: Nat x Nat -> Nat       -- integer division
    mod: Nat x Nat -> Nat       -- integer remainder
    even: Nat -> Bool           -- even number predicate


preconditions
    
    pred(x):      x > 0                 
    sub(x, y):    (x > y) or (x =* y)   
    div(x, y):    y > 0                 
    mod(x, y):    y > 0                 


axioms
    x, y: Nat
    add(x, 0)             = x
    add(x, suc(y))        = suc (add(x, y))
    
    0 =* 0                = true
    0 =* suc (x)          = false
    suc (x) =* 0          = false
    suc (x) =* suc (y)    = x =* y
    
    0 > suc(y)            = false
    suc(x) > 0            = true
    suc(x) > suc(y)       = x > y


    pred(suc(x)) = x


    sub(x, 0) = x
    sub(suc(x), suc(y)) = sub(x, y)


    mult(x, 0) = 0
    mult(x, suc(y)) = add(x, mult(x, y))


    div(0, y) = 0
    div(x, y) = 
        if y > x then 0 
        else suc(div(sub(x, y), y))

    mod(0, y) = 0
    mod(x, y) = 
        if y > x then x 
        else mod(sub(x, y), y)


    even(0) = true
    even(suc(0)) = false
    even(suc(suc(x))) = even(x)