package iut.gon.sae2.map;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import iut.gon.sae2.Exception.UnknownPlaceException;

class PathTest {

	@Test
	void test() throws UnknownPlaceException {
		World w = new World();
		Place place1 = new Place(w);
		Place place2 = new Place(w);
		Place place3 = new Place(w);
		Place place4 = new Place(w);
		w.addPlace(place1);
		w.addPlace(place2);
		w.addPlace(place3);
		w.addPlace(place4);
		Path path = new Path(w, place1, place2, 0);
		Path path2 = new Path(w, place1, place3, 2);
		Path path3 = new Path(w, place4, place2, 5);
		assertEquals(path.lenght, 0);
		assertEquals(path.firstPlace, place1);
		assertEquals(path.secondePlace, place2);
		assertEquals(path2.lenght, 2);
		assertEquals(path2.firstPlace, place1);
		assertEquals(path2.secondePlace, place3);
		assertEquals(path3.lenght, 5);
		assertEquals(path3.firstPlace, place4);
		assertEquals(path3.secondePlace, place2);
	}
	
	@Test
	void testException() {
		World w = new World();
		Place place1 = new Place(w);
		Place place2 = new Place(w);
		Place place3 = new Place(w);
		Place place4 = new Place(w);
		w.addPlace(place1);
		w.addPlace(place2);
		w.addPlace(place3);
		assertThrows(UnknownPlaceException.class, ()->{
			new Path(w, place1, place4, 0);
		});
	}

}
