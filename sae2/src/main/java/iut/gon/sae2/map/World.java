package iut.gon.sae2.map;

import java.util.*;
import java.util.function.BiConsumer;

import iut.gon.sae2.*;
/**
 * 
 */
public class World {


    private String name; // the name of the world
    public HashMap<Place, HashMap<Path, Place>> cache; // a list of different places and all the places that are linked to others
	
    /**
     * Default constructor for a world
     */
    public World() {
    	this.name = "";
    	this.cache = new HashMap<Place, HashMap<Path, Place>>();
    }

    //constructor with a name
    public World(String name) {
    	this.name = name;
    	this.cache = new HashMap<Place, HashMap<Path, Place>>();
    }

    /**
     * @param place
     * @brief put a new Place in the list of places
     */
    public void addPlace(Place place) {
        cache.put(place, null);
    }

    //getter and setter for name
    public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}


	/**
     * @param path
     * @brief allows you to put a path between 2 locations in the list
     */
    public void addPath(Path path) {
        Place place1 = path.firstPlace;
        Place place2 = path.secondePlace;
        HashMap<Path, Place> chemin = new HashMap<Path, Place>();
        chemin.put(path, place2);
        cache.put(place1, chemin);
        chemin.clear();
        chemin.put(path, place1);
        cache.put(place2, chemin);
    }

    /**
     * @param name
     * @brief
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
}
