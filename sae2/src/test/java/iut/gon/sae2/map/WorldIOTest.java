package iut.gon.sae2.map;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.Test;

import iut.gon.sae2.Exception.UnknownPlaceException;

class WorldIOTest {

	@Test
	void test() throws IOException, UnknownPlaceException {
		World w = new World();
		Place place1 = new Place(w);
		Place place2 = new Place(w);
		Place place3 = new Place(w);
		w.addPlace(place1);
		w.addPlace(place2);
		w.addPlace(place3);
		w.addPath(new Path(w,place1,place2,0));
		w.addPath(new Path(w,place2,place3,0));
		w.addPath(new Path(w,place3,place1,0));
		File f = new File("test.txt");
		WorldIO.saveWorld(w, f);
	}

}
