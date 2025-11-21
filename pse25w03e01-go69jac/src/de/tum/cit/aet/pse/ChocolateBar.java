package de.tum.cit.aet.pse;

public class ChocolateBar implements Treat {
    
    private Ingredient ingredient;

    public ChocolateBar(Ingredient ingredient) {

        if (ingredient == ingredient.SPECIAL_INGREDIENT) {
            System.out.println("SPECIAL_INGREDIENT is not allowed for ChocolateBar");
        }
        this.ingredient = ingredient;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }
}
