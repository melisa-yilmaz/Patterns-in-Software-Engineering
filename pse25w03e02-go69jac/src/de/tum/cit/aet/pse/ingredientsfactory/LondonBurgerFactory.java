package de.tum.cit.aet.pse.ingredientsfactory;

import de.tum.cit.aet.pse.ingredients.cheese.Cheese;
import de.tum.cit.aet.pse.ingredients.bun.SesameBun;
import de.tum.cit.aet.pse.ingredients.cheese.CheddarCheese;
import de.tum.cit.aet.pse.ingredients.sauce.Ketchup;
import de.tum.cit.aet.pse.ingredients.sauce.Sauce;
import de.tum.cit.aet.pse.ingredients.veggie.*;
import de.tum.cit.aet.pse.ingredients.bun.Bun;

import java.util.List;

public class LondonBurgerFactory implements BurgerFactory {

	@Override
	public Bun createBun() {
		return new SesameBun();
	}

	@Override
	public Sauce createSauce() {
		return new Ketchup();
	}

	@Override
	public Cheese createCheese() {
		return new CheddarCheese();
	}

	@Override
	public List<Veggie> createVeggies() {
		return List.of(new Onion(), new Tomato(), new Pickle());
	}
}
