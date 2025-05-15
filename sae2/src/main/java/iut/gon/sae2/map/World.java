package iut.gon.sae2.map;

import java.util.*;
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
    }



    /**
     * @param place
     */
    public void addPlace(Place place) {
        // TODO implement here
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
        // TODO implement here
    }

    /**
     * @param name
     */
    public Place getPlaceFromName(String name) {
        // TODO implement here
    	return null;
    }

    /**
     * @param id
     */
    public Place getPlaceFromId(int id) {
        // TODO implement here
    	return null;
    }

    /**
     * @param place 
     * @return
     */
    public HashMap<Path, Place> getPathsFrom(Place place) {
        // TODO implement here
        return null;
    }

}
