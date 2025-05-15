package iut.gon.sae2.map;

import java.util.*;
import java.util.function.BiConsumer;

import iut.gon.sae2.*;
/**
 * 
 */
public class World {


    private String name;
    public HashMap<Place, HashMap<Path, Place>> cache;
	
    /**
     * Default constructor
     */
    public World() {
    	this.name = "";
    	this.cache = new HashMap<Place, HashMap<Path, Place>>();
    }



    /**
     * @param place
     */
    public void addPlace(Place place) {
        cache.put(place, null);
    }

    public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	/**
     * @param path
     */
    public void addPath(Path path) {
        Place place1 = path.firstPlace;
        Place place2 = path.secondePlace;
        HashMap<Path, Place> chemin = new HashMap<Path, Place>();
        chemin.put(path, place2);
        cache.put(place1, chemin);
    }

    /**
     * @param name
     */
    public Place getPlaceFromName(String name) {
    	Place place = new Place();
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
    	Place place = new Place();
    	for(Place p : cache.keySet()) {
    		if(p.getId() == id) {
    			place = p;
    		}
    	}
    	return place;
    }

    /**
     * @param place 
     * @return
     */
    public HashMap<Path, Place> getPathsFrom(Place place) {
        if (cache.containsKey(place) == true) {
        	return cache.get(place);
        }
        return null;
    }
    public static void main(String args[]) {
    	World newWorld = new World();
    	newWorld.addPlace(new Place());
    	newWorld.addPlace(new Place());
    	newWorld.addPlace(new Place());
    	newWorld.addPlace(new Place());
    	newWorld.getPlaceFromName(null);
    }

}
