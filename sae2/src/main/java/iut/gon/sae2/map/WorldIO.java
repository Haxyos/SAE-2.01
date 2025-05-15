package iut.gon.sae2.map;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.util.Scanner;

public class WorldIO {

	public static void saveWorld(World w, File f) throws IOException {
		FileWriter writer = new FileWriter(f);
		String debutSave = "{\n\"world\":" + w.getName() + ",\n \"places\": [\n";
		writer.write(debutSave);
		for (Place p : w.cache.keySet()) {
			String chainePlace = "{\n\"id\" : " + p.getId() + ", \n\"name\" : " + p.getName() + ", \n\"description\" : "
					+ p.getDescription() + ", \n\"monster\" : ";
			writer.write(chainePlace);
			if (p.getMonster() != null) {
				String chaineMonstre = "{\n\"name\": " + p.getMonster().getName() + ",\n\"hp\" : "
						+ p.getMonster().getCurrentHP() + ", \n\"armor\" : " + p.getMonster().getArmor() + ", \n\"attack\":"
						+ p.getMonster().getAttack() + "},\n";
				writer.write(chaineMonstre);
			} else {
				String chaineMonstreVide = "null,";
				writer.write(chaineMonstreVide);
			}
			String chainePlace2 = "\n \"end\" : " + p.isEnd() + ", \n\"start\" : " + p.isStart() + ", \n\"defeat\""
					+ p.isDefeat() + "\n},\n";
			writer.write(chainePlace2);
		}
		String chaineSuite = "], \"paths\" : [\n";
		writer.write(chaineSuite);

		for (Place p : w.cache.keySet()) {
			if (p.getPaths() != null){
				for (Path pa : p.getPaths().keySet()) {
					String path = "{\"firstPlace\"," + pa.firstPlace.getId() + ", \n\"secondPlace\" : " + pa.secondePlace.getId()
							+ ",\n\"distance\" : " + pa.lenght + "\n}\n";
					writer.write(path);
				}
			}
		}
		String finSave = "]\n}\n";
		writer.write(finSave);
		writer.close();
	}

	public static World loadWorld(InputStream input) throws IOException {
		World world = new World();
		String chaine = "";
		int content;
		while((content = input.read()) != -1) {
			chaine = chaine +(char)content;
		}
		JSONObject object = new JSONObject();
		object.parse();
		world.setName(object.getString("world"));
		Place place = new Place(world);
		place.setId(object.getNumber());
		return world;
	}
}
