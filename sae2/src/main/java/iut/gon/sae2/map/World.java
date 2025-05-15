package iut.gon.sae2.map;

import java.util.*;
/**
 * Classe représentant un monde contenant des lieux et des chemins entre eux.
 */
public class World {

    private String name; // Nom du monde
    public HashMap<Place, HashMap<Path, Place>> cache; // Stocke les lieux et leurs chemins associés

    /**
     * Constructeur par défaut pour un monde.
     */
    public World() {
    	this.name = "";
    	this.cache = new HashMap<Place, HashMap<Path, Place>>();
    }

    /**
     * Constructeur avec un nom pour le monde.
     * @param name Nom du monde.
     */
    public World(String name) {
    	this.name = name;
    	this.cache = new HashMap<Place, HashMap<Path, Place>>();
    }

    /**
     * Ajoute un lieu au monde.
     * @param place Le lieu à ajouter.
     */
    public void addPlace(Place place) {
        cache.put(place, null);
    }

    // Getter et setter pour le nom du monde
    public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

    /**
     * Ajoute un chemin entre deux lieux.
     * @param path Le chemin à ajouter.
     */
    public void addPath(Path path) {
        Place place1 = path.firstPlace;
        Place place2 = path.secondePlace;
        HashMap<Path, Place> chemin = new HashMap<Path, Place>();
        cache.computeIfAbsent(place1, k -> new HashMap<>()).put(path, place2);
        cache.computeIfAbsent(place2, k -> new HashMap<>()).put(path, place1);
    }

    /**
     * Récupère un lieu par son nom.
     * @param name Nom du lieu.
     * @return Le lieu correspondant ou null s'il n'existe pas.
     */
    public Place getPlaceFromName(String name) {
    	Place place = new Place(this);
    	for(Place p : cache.keySet()) {
    		if(p.getName() == name) {
    			place = p;
    		}
    	}
    	return place;
    }

    /**
     * @param id
     */
    public Place getPlaceFromId(int id) {
    	Place place = new Place(this);
    	for(Place p : cache.keySet()) {
    		if(p.getId() == id) {
    			place = p;
    		}
    	}
    	return place;
    }

    /**
     * Récupère un lieu par son identifiant.
     * @param id L'identifiant du lieu.
     * @return Le lieu correspondant ou null s'il n'existe pas.
     */
    public Place getPlaceById(int id) {
        for (Place place : cache.keySet()) {
            if (place.getId() == id) {
                return place;
            }
        }
        return null; // Retourne null si aucun lieu avec cet ID n'est trouvé
    }

    /**
     * Récupère les chemins associés à un lieu donné.
     * @param place Le lieu pour lequel récupérer les chemins.
     * @return Une map des chemins et des lieux adjacents.
     */
    public HashMap<Path, Place> getPathsFrom(Place place) {
        if (cache.containsKey(place) == true) {
        	return cache.get(place);
        }
        return null;
    }
}
