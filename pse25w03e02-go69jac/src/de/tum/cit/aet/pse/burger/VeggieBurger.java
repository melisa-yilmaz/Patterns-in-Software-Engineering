package de.tum.cit.aet.pse.burger;
import de.tum.cit.aet.pse.ingredients.patty.Vegan;
import de.tum.cit.aet.pse.ingredientsfactory.BurgerFactory;

public class VeggieBurger extends Burger {
    
    	public VeggieBurger(String name, BurgerFactory ingredientFactory) {
		super(name, ingredientFactory);
	}

	@Override
	public void prepare() {
		System.out.println("Preparing " + this.getName());
        BurgerFactory ingredientFactory = getIngredientFactory();
		this.setBun(ingredientFactory.createBun());
		this.setSauce(ingredientFactory.createSauce());
		this.setVeggies(ingredientFactory.createVeggies());
		this.setPatty(new Vegan());
        this.setCheese(ingredientFactory.createCheese());
	}
}
