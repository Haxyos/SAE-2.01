package iut.gon.sae2.map;

import java.util.*;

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
    public Path(Place firstPlace, Place secondPlace, int lenght) throws UnknownPlaceException{
    	this.firstPlace = firstPlace;
    	this.secondePlace = secondPlace;
    	this.lenght = lenght;
    }
    
    

}
