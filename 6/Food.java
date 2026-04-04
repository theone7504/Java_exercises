/*
    public interface Comparable<T>
This interface imposes a total ordering on the objects of each class that implements it. This ordering is referred to as the class's natural ordering, and the class's compareTo method is referred to as its natural comparison method.
Lists (and arrays) of objects that implement this interface can be sorted automatically by Collections.sort (and Arrays.sort). Objects that implement this interface can be used as keys in a sorted map or as elements in a sorted set, without the need to specify a comparator.

The natural ordering for a class C is said to be consistent with equals if and only if e1.compareTo(e2) == 0 has the same boolean value as e1.equals(e2) for every e1 and e2 of class C. Note that null is not an instance of any class, and e.compareTo(null) should throw a NullPointerException even though e.equals(null) returns false.

It is strongly recommended (though not required) that natural orderings be consistent with equals. This is so because sorted sets (and sorted maps) without explicit comparators behave "strangely" when they are used with elements (or keys) whose natural ordering is inconsistent with equals. In particular, such a sorted set (or sorted map) violates the general contract for set (or map), which is defined in terms of the equals method.

For example, if one adds two keys a and b such that (!a.equals(b) && a.compareTo(b) == 0) to a sorted set that does not use an explicit comparator, the second add operation returns false (and the size of the sorted set does not increase) because a and b are equivalent from the sorted set's perspective.

Virtually all Java core classes that implement Comparable have natural orderings that are consistent with equals. One exception is java.math.BigDecimal, whose natural ordering equates BigDecimal objects with equal values and different precisions (such as 4.0 and 4.00).

For the mathematically inclined, the relation that defines the natural ordering on a given class C is:


       {(x, y) such that x.compareTo(y) <= 0}.
 
The quotient for this total order is:

       {(x, y) such that x.compareTo(y) == 0}.
 
It follows immediately from the contract for compareTo that the quotient is an equivalence relation on C, and that the natural ordering is a total order on C. When we say that a class's natural ordering is consistent with equals, we mean that the quotient for the natural ordering is the equivalence relation defined by the class's equals(Object) method:
     {(x, y) such that x.equals(y)}. 
This interface is a member of the Java Collections Framework.

Since:
1.2
See Also:
Comparator
    */
import java.util.Arrays;
import java.util.Random;

public class Food implements Comparable<Food> {
    
    // Provided constant
    private static final String[] TYPES = {"Apple", "Pear", "Cookie", "Grape"};
    
    private String type;
    private int calories;
    
    public Food(String type, int calories) {
        // TODO: only allow objects of types that are listed in TYPES
        boolean isValid = false;
        for (String validType : TYPES) {
            if (validType.equals(type)) {
                isValid = true;
                break;
            }
        }
        
        if (!isValid) {
            throw new IllegalArgumentException("Invalid food type: " + type);
        }
        
        this.type = type;
        this.calories = calories;
    }

    public String toString(){
         // TODO: return a String with the attributes
         return this.type + " (" + this.calories + " cal)";
    }
    public int compareTo(Food o) {
        // TODO: make the food comparable
        // formula = length of the name * calories
        int myScore = this.type.length() * this.calories;
        int otherScore = o.type.length() * o.calories;
        // Returns negative if this < o, positive if this > o, 0 if equal
        return Integer.compare(myScore, otherScore);
    }
    public String getType() {
        // TODO: return property
        return this.type;
    }
    public int getCalories() {
        // TODO: return property
        return this.calories;
    }
    public static Food[] createSortedRandomList(int n) {
        // TODO: create a list with n random instances and sort them
        Food[] foods = new Food[n];
        Random rand = new Random();
        
        for (int i = 0; i < n; i++) {

            String randomType = TYPES[rand.nextInt(TYPES.length)];
            int randomCalories = 50 + rand.nextInt(150);
            foods[i] = new Food(randomType, randomCalories);
        }    
        //natural ordering defined in compareTo
        Arrays.sort(foods);
        return foods;
    }

    public static void main(String[] args) {
        // TODO: your test cases
        Food f1 = new Food("Apple", 100); // 5 * 100 = 500
        Food f2 = new Food("Cookie", 90); // 6 * 90 = 540
        
        System.out.println(f1 + " vs " + f2);
        System.out.println("Comparison: " + f1.compareTo(f2)); 
        // Should be negative because 500 < 540
        
        System.out.println("\n Sorted: ");
        Food[] randomList = createSortedRandomList(5);
        for (Food f : randomList) {
            int score = f.getType().length() * f.getCalories();
            System.out.println(f + " -> " + score);
        }
    }
}