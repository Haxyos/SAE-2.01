package iut.gon.sae2.map;

import iut.gon.sae2.Exception.UnknownPlaceException;

/**
 * 
 */
public class Path {

	public Place firstPlace;
	public Place secondePlace;
	public int lenght;

    /**
     * Default constructor
     */
    public Path(World w, Place firstPlace, Place secondPlace, int lenght) throws UnknownPlaceException{
    	if (w.cache.containsKey(firstPlace) == false || w.cache.containsKey(secondPlace) == false) {
    		throw new UnknownPlaceException();
    	}
    	this.firstPlace = firstPlace;
    	this.secondePlace = secondPlace;
    	this.lenght = lenght;
    }
    
    

}
