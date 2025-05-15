package iut.gon.sae2.map;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.Test;

class WorldIOTest {

	@Test
	void test() throws IOException {
		World w = new World();
		w.addPlace(new Place(w));
		w.addPlace(new Place(w));
		w.addPlace(new Place(w));
		File f = new File("test.txt");
		WorldIO.saveWorld(w, f);
	}

}
