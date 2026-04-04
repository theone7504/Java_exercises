Type Set[Item]
import Bool, Nat
Operators
   empty_set: Set --> Set
   is_empty: Set  --> bool
   insert: Set x Item --> Set
   is_in: Set x Item --> bool
   size: Set --> Nat
   union: Set x Set --> Set
   intersection: Set x Set --> Set

Axioms
  for all s, t: Set[Item]; i, j: Item

  insert(insert(s,i),j) = insert(insert(s,j),i) //commutativity
  insert(insert(s,i),i) = insert(s,i) // no duplicate elements

  is_empty(empty_set) = true
  is_empty(insert(s, i)) = false

  is_in (empty_set, i) = false
  is_in (insert(s, i), j) =
  if i=j then true else is_in(s, j)

  size(empty_set) = 0
  size(insert(s, i)) = 
  if is_in(s, i) then size(s)     
  else size(s) + 1                

  union(empty_set, t) = t
  union(insert(s, i), t) = insert(union(s, t), i)

  intersect(empty_set, t) = empty_set
  intersect(insert(s, i), t) = 
      if is_in(t, i) then insert(intersect(s, t), i) else intersect(s, t)


size: Counts the elements. We check is_in to skip duplicates.
Example: size({A, B, A}) -> The second 'A' is found by is_in, so we don't count it. Returns 2.

Union: Combines two sets. We take items from the first set one by one and insert them into the second set.
Example: union({A}, {B}) -> Takes 'A' from the first set and inserts it into {B}. Result: {A, B}.

Intersect: Finds common elements. We look at every item in the first set; if it's also in the second set, we keep it. If not, we throw it away.
Example: intersect({A, B}, {B, C}) -> 'A' is not in {B, C} (dropped). 'B' is in {B, C} (kept). Result: {B}.