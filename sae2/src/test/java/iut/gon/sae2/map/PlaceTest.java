package iut.gon.sae2.map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

import java.util.ArrayList;
import java.util.HashMap;

import org.junit.jupiter.api.Test;

import iut.gon.sae2.Exception.UnknownPlaceException;

public class PlaceTest {
	
	@Test
	public void Test() throws UnknownPlaceException{
		World world = new World();
		Place place = new Place(0, "Gouloundour", "Beaucoup de goblin", false, false, false, world);
		Place place2 = new Place(1, "blackout", "il fait noir", false, false, false, world);
		Place place3 = new Place(2, "lightning", "wow, il pleut", false, false, false, world);
		assertEquals(place.getId(), 0);
		assertEquals(place.getName(),"Gouloundour");
		assertEquals(place.getDescription(), "Beaucoup de goblin");
		assertFalse(place.isEnd());
		assertFalse(place.isStart());
		assertFalse(place.isDefeat());
		world.cache.put(place, null);
		world.cache.put(place2, null);
		world.cache.put(place3, null);
		world.addPath(new Path(world, place, place2, 4));
		world.addPath(new Path(world, place, place3, 7));
		ArrayList<Place> liste = new ArrayList<Place>();
		liste.add(place2);
		liste.add(place3);
		assertEquals(place.getAdjacentsPlace(), liste);
	}
}
