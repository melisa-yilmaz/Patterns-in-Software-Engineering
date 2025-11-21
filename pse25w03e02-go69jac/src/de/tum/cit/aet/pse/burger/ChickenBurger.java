package de.tum.cit.aet.pse.burger;

import de.tum.cit.aet.pse.ingredients.patty.Chicken;
import de.tum.cit.aet.pse.ingredientsfactory.BurgerFactory;

public class ChickenBurger extends Burger {

	public ChickenBurger(String name, BurgerFactory ingredientFactory) {
		super(name, ingredientFactory);
	}

	@Override
	public void prepare() {
		System.out.println("Preparing " + this.getName());
        BurgerFactory ingredientFactory = getIngredientFactory();
		this.setBun(ingredientFactory.createBun());
		this.setSauce(ingredientFactory.createSauce());
		this.setVeggies(ingredientFactory.createVeggies());
		this.setPatty(new Chicken());
		this.setCheese(ingredientFactory.createCheese());
	}
}
