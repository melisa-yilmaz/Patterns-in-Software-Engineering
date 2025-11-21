package de.tum.cit.aet.pse;

public final class FactoryGuest {

    private WillyWonkaFactory factory;

    private FactoryGuest(WillyWonkaFactory factory) {
        this.factory = factory;
    }

    public static void main(String[] args) {

        // TODO Instantiate the Willy Wonka Factory

		// TODO Uncomment the following code and instantiate the objects
		// TODO Make sure the program does not crash upon exception being thrown and in such a case
		//       the error message (not the stack trace) are printed to the System.out
		// TODO Exactly after each object is instantiated call the getIngredient() method on the instance and print
		//      the output to the System.out (each on a new line)

		//Treat myFirstTreat;
		//Treat mySecondTreat;
		//Treat myThirdTreat;

        // ✅ Instantiate the Willy Wonka Factory
        WillyWonkaFactory factory = new WillyWonkaFactory();

        try {
            // ✅ Create ChocolateBar (SPECIAL_INGREDIENT + CHOCOLATE)
            Treat myFirstTreat = factory.createTreat(Ingredient.SPECIAL_INGREDIENT, Ingredient.CHOCOLATE);
            System.out.println(myFirstTreat.getIngredient());
        } catch (UnknownRecipeException e) {
            System.out.println(e.getMessage());
        }

        try {
            // ✅ Create JellyBean (SPECIAL_INGREDIENT + GELATINE)
            Treat mySecondTreat = factory.createTreat(Ingredient.SPECIAL_INGREDIENT, Ingredient.GELATINE);
            System.out.println(mySecondTreat.getIngredient());
        } catch (UnknownRecipeException e) {
            System.out.println(e.getMessage());
        }

        try {
            // ✅ Invalid combination (CHOCOLATE + GELATINE) → should throw exception
            Treat myThirdTreat = factory.createTreat(Ingredient.CHOCOLATE, Ingredient.GELATINE);
            System.out.println(myThirdTreat.getIngredient());
        } catch (UnknownRecipeException e) {
            System.out.println(e.getMessage());
        }
    }
	WillyWonkaFactory getFactory() {
		return factory;
	}

}
