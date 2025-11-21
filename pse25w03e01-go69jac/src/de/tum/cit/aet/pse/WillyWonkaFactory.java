package de.tum.cit.aet.pse;

public class WillyWonkaFactory {

   public WillyWonkaFactory() {
   }

   public Treat createTreat(Ingredient ingredient1, Ingredient ingredient2) {

        Treat treat;

        if (ingredient1 == Ingredient.SPECIAL_INGREDIENT || ingredient2 == Ingredient.SPECIAL_INGREDIENT) {

            if (ingredient1 == Ingredient.CHOCOLATE || ingredient2 == Ingredient.CHOCOLATE) {
                treat = new ChocolateBar(Ingredient.CHOCOLATE);
            }
            else if (ingredient1 == Ingredient.GELATINE || ingredient2 == Ingredient.GELATINE) {
                treat = new JellyBean(Ingredient.GELATINE);
            }
            else {
                throw new UnknownRecipeException("Unknown recipe!");
            }
        }

        else {
            throw new UnknownRecipeException("The special ingredient is missing!");
        }
        
        return treat;
   }

}
