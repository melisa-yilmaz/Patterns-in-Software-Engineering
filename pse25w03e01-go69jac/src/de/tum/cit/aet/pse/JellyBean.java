package de.tum.cit.aet.pse;

public class JellyBean implements Treat {
    
    private Ingredient ingredient;

    public JellyBean(Ingredient ingredient) {

        if (ingredient == ingredient.SPECIAL_INGREDIENT) {
            System.out.println("SPECIAL_INGREDIENT is not allowed for JellyBean");
        }

        this.ingredient = ingredient;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }
}
