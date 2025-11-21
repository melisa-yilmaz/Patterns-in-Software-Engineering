package de.tum.cit.aet.pse.ingredientsfactory;

import de.tum.cit.aet.pse.ingredients.bun.Brioche;
import de.tum.cit.aet.pse.ingredients.sauce.Barbecue;
import de.tum.cit.aet.pse.ingredients.sauce.Sauce;
import de.tum.cit.aet.pse.ingredients.veggie.*;
import de.tum.cit.aet.pse.ingredients.bun.Bun;
import de.tum.cit.aet.pse.ingredients.cheese.Cheese;
import de.tum.cit.aet.pse.ingredients.cheese.AmericanCheese;

import java.util.List;

public class NYBurgerFactory implements BurgerFactory {

	@Override
	public Bun createBun() {
		return new Brioche();
	}

	@Override
	public Sauce createSauce() {
		return new Barbecue();
	}
	
	@Override
	public Cheese createCheese() {
		return new AmericanCheese();
	}


	@Override
	public List<Veggie> createVeggies() {
		return List.of(new Tomato(), new Lettuce(), new Pickle(), new Onion());
	}
}
