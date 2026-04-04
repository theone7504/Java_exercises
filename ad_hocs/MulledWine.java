import java.util.Arrays;
import java.util.stream.Collectors;

public class MulledWine implements Comparable<MulledWine> {

    public static class Ingredient {
        final String name;
        final int price;

        public Ingredient(String name, int price) {
            this.name = name;
            this.price = price;
        }
    }

    private final Ingredient[] ingredients;

    public MulledWine(Ingredient[] ingredients) {
        this.ingredients = ingredients;
    }

    public int countIngredients() {
        return ingredients.length;
    }
//
    public int getTotalPrice() {
        int total = 0;
        for (Ingredient ing : ingredients) {//neat for loop
            total += ing.price;
        }
        return total;
    }

    @Override
    public String toString() {
        if (ingredients.length == 0) return "Empty Glass";
        return Arrays.stream(ingredients)
                .map(i -> i.name)
                .collect(Collectors.joining(", "));
    }

    @Override
    public int compareTo(MulledWine other) {
        // sort by total price
        int p = Integer.compare(this.getTotalPrice(), other.getTotalPrice());
        if (p != 0) return p;
        // tie-breaking: fewer ingredients first
        return Integer.compare(this.countIngredients(), other.countIngredients());
    }

    public static void main(String[] args) {
        final Ingredient RED_WINE = new Ingredient("Red Wine", 5);
        final Ingredient WHITE_WINE = new Ingredient("White Wine", 4);
        final Ingredient CIDER = new Ingredient("Cider", 4);
        final Ingredient NONALCOHOLIC_PUNCH = new Ingredient("Nonalcoholic Punch", 3);
        final Ingredient SPICES = new Ingredient("Spices", 0);

        final Ingredient RUM_SHOT = new Ingredient("Shot of Rum", 1);
        final Ingredient AMARETTO_SHOT = new Ingredient("Shot of Amaretto", 1);

        final MulledWine EMPTY_GLASS =
                new MulledWine(new Ingredient[]{});

        final MulledWine REGULAR_RED =
                new MulledWine(new Ingredient[]{ RED_WINE, SPICES });

        final MulledWine LARGE_RED =
                new MulledWine(new Ingredient[]{ RED_WINE, RED_WINE, SPICES, SPICES });

        final MulledWine REGULAR_RED_WITH_RUM_SHOT =
                new MulledWine(new Ingredient[]{ RED_WINE, SPICES, RUM_SHOT });

        final MulledWine REGULAR_NONALCOHOLIC =
                new MulledWine(new Ingredient[]{ NONALCOHOLIC_PUNCH });

        //More examples
        final MulledWine AMARETTO_RED =
                new MulledWine(new Ingredient[]{ RED_WINE, SPICES, AMARETTO_SHOT });

        final MulledWine WHITE_WITH_SPICES =
                new MulledWine(new Ingredient[]{ WHITE_WINE, SPICES });

        MulledWine[] menu = new MulledWine[]{
                EMPTY_GLASS,
                REGULAR_RED,
                LARGE_RED,
                REGULAR_RED_WITH_RUM_SHOT,
                REGULAR_NONALCOHOLIC,
                AMARETTO_RED,
                WHITE_WITH_SPICES
        };

        Arrays.sort(menu);

        for (MulledWine m : menu) {
            System.out.println(m + " costs " + m.getTotalPrice());
        }
    }
}
