package iut.gon.sae2.map;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;

public class WorldIO {
	public static void saveWorld(World w, File f) throws IOException {
		FileWriter writer = new FileWriter(f);
		String chaine = "{\n\"world\":" + w.getName() + ", \"places\": [\n";
		writer.write(chaine);
		for (Place p : w.cache.keySet()) {
			String chainePlace = "{\n\"id\" : " + p.getId() + ", \"name\" : " + p.getName() + ", \"description\" : "
					+ p.getDescription() + ", \"monster\" : ";
			writer.write(chaine);
			if (p.getMonster() != null) {
				String chaineMonstre = "{\n\"name\": " + p.getMonster().getName() + ",\"hp\" : "
						+ p.getMonster().getCurrentHP() + ", \"armor\" : " + p.getMonster().getArmor() + ", \"attack\""
						+ p.getMonster().getAttack() + "";
				writer.write(chaineMonstre);
			} else {
				String chaineMonstreVide = "null,";
				writer.write(chaineMonstreVide);
			}
			String chainePlace2 = "}\n, \"end\" : "+p.isEnd()+", \"start\" : "+p.isStart()+", \"defeat\""+p.isDefeat()+"}";
			writer.write(chainePlace2);
		}
		String chaineSuite = "], \"paths\" : [\n";
		writer.write(chaineSuite);
		
		for (Place p : w.cache.keySet()){
			for (Path pa : w.cache.get(p).keySet()) {
				
		}
		writer.write(chaine);
		writer.close();
	}

	}

	public static void loadWorld(InputStream input) {

	}

	public static void main(String[] args) throws IOException {
		World w = new World();
		w.addPlace(new Place());
		w.addPlace(new Place());
		w.addPlace(new Place());
		File f = new File("test.txt");
		saveWorld(w, f);
	}
}
