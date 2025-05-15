package iut.gon.sae2.map;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import iut.gon.sae2.json.JSONObject;
import iut.gon.sae2.json.JSONParser;
import iut.gon.sae2.json.JSONArray;
import iut.gon.sae2.entity.Monster;

/**
 * Classe utilitaire pour sauvegarder et charger un monde depuis/vers un fichier JSON.
 */
public class WorldIO {
	/**
	 * Sauvegarde un monde dans un fichier JSON.
	 * @param w Le monde à sauvegarder.
	 * @param f Le fichier dans lequel sauvegarder.
	 * @throws IOException En cas d'erreur d'écriture.
	 */
	public static void saveWorld(World w, File f) throws IOException {
		FileWriter writer = new FileWriter(f);
		StringBuilder debutSave = new StringBuilder("{\n\"world\": \"" + w.getName() + "\",\n \"places\": [\n");
		writer.write(debutSave.toString());
		boolean firstPlace = true;
		for (Place p : w.cache.keySet()) {
			if (!firstPlace) {
				writer.write(",\n");
			}
			firstPlace = false;
			String chainePlace = "{\n\"id\": " + p.getId() + ", \n\"name\": \"" + p.getName() + "\", \n\"description\": \""
					+ p.getDescription() + "\", \n\"monster\": ";
			writer.write(chainePlace);
			if (p.getMonster() != null) {
				String chaineMonstre = "{\n\"name\": \"" + p.getMonster().getName() + "\",\n\"hp\": "
						+ p.getMonster().getCurrentHP() + ", \n\"armor\": " + p.getMonster().getArmor() + ", \n\"attack\": "
						+ p.getMonster().getAttack() + "\n}";
				writer.write(chaineMonstre);
			} else {
				writer.write("null");
			}
			String chainePlace2 = ",\n\"end\": " + p.isEnd() + ", \n\"start\": " + p.isStart() + ", \n\"defeat\": "
					+ p.isDefeat() + "\n}";
			writer.write(chainePlace2);
		}
		writer.write("\n], \"paths\": [\n");

		boolean firstPath = true;
		for (Place p : w.cache.keySet()) {
			if (p.getPaths() != null) {
				for (Path pa : p.getPaths().keySet()) {
					if (!firstPath) {
						writer.write(",\n");
					}
					firstPath = false;
					String path = "{\n\"firstPlace\": " + pa.firstPlace.getId() + ", \n\"secondPlace\": " + pa.secondePlace.getId()
							+ ",\n\"distance\": " + pa.lenght + "\n}";
					writer.write(path);
				}
			}
		}
		writer.write("\n]\n}\n");
		writer.close();
	}
	/**
	 * Charge un monde depuis un fichier JSON.
	 * @param input Le flux d'entrée contenant les données JSON.
	 * @return Le monde chargé.
	 * @throws IOException En cas d'erreur de lecture.
	 */
	public static World loadWorld(InputStream input) throws IOException {
		World world = new World();
		StringBuilder chaine = new StringBuilder();
		int content;
		while ((content = input.read()) != -1) {
			chaine.append((char) content);
		}
		JSONObject object = new JSONParser(chaine.toString()).parse();
		world.setName(object.getString("world"));
		JSONArray placesArray = object.getJSONArray("places");
		for (int i = 0; i < placesArray.size(); i++) {
			JSONObject placeObject = placesArray.getJSONObject(i);
			Place place = new Place(world);
			place.setId(placeObject.getNumber("id").intValue());
			place.setName(placeObject.getString("name"));
			place.setDescription(placeObject.getString("description"));
			if (placeObject.getJSONObject("monster") != null) {
				JSONObject monsterObject = placeObject.getJSONObject("monster");
				Monster monster = new Monster(monsterObject.getString("name"));
				monster.setCurrentHP(monsterObject.getNumber("hp").intValue());
				monster.setArmor(monsterObject.getNumber("armor").intValue());
				monster.setAttack(monsterObject.getNumber("attack").intValue());
				place.setMonster(monster);
			} else {
				place.setMonster(null);
			}
			place.setEnd(placeObject.getBoolean("end"));
			place.setStart(placeObject.getBoolean("start"));
			place.setDefeat(placeObject.getBoolean("defeat"));
			world.cache.put(place, null);
		}
		JSONArray pathsArray = object.getJSONArray("paths");
		for (int i = 0; i < pathsArray.size(); i++) {
			JSONObject pathObject = pathsArray.getJSONObject(i);
			Place firstPlace = world.getPlaceById(pathObject.getNumber("firstPlace").intValue());
			Place secondPlace = world.getPlaceById(pathObject.getNumber("secondPlace").intValue());
			int distance = pathObject.getNumber("distance").intValue();
			firstPlace.addPath(secondPlace, distance);
		}
		return world;
	}
}
