package de.tum.cit.aet.pse.burger;

import de.tum.cit.aet.pse.ingredients.patty.Beef;
import de.tum.cit.aet.pse.ingredientsfactory.BurgerFactory;

public class BeefBurger extends Burger {

	public BeefBurger(String name, BurgerFactory ingredientFactory) {
		super(name, ingredientFactory);
	}

	@Override
	public void prepare() {
		System.out.println("Preparing " + this.getName());
        BurgerFactory ingredientFactory = getIngredientFactory();
		this.setBun(ingredientFactory.createBun());
		this.setSauce(ingredientFactory.createSauce());
		this.setVeggies(ingredientFactory.createVeggies());
		this.setPatty(new Beef());
		this.setCheese(ingredientFactory.createCheese());
	}
}
