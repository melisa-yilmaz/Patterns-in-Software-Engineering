package de.tum.cit.aet.pse.ingredientsfactory;

import de.tum.cit.aet.pse.ingredients.sauce.Sauce;
import de.tum.cit.aet.pse.ingredients.veggie.Veggie;
import de.tum.cit.aet.pse.ingredients.bun.Bun;
import de.tum.cit.aet.pse.ingredients.cheese.Cheese;
import java.util.List;

public interface BurgerFactory {

	Bun createBun();

	Sauce createSauce();

	List<Veggie> createVeggies();

	//TODO: Extend the BurgerFactory with a method to create cheese for the burger
	Cheese createCheese();
	

}
