package iut.gon.sae2.map;

import java.util.*;
import iut.gon.sae2.*;

/**
 * 
 */
public class Place {

  
    private int id;
    private String name;
    private Monster monster;
    private String description;
    private boolean isEnd;
    private boolean isStart;
    private boolean isDefeat;

    /**
     * Default constructor
     */
    public Place() {
    	this.id = 0;
    	this.name = "";
    	this.monster = null;
    	this.description = "";
    	this.isEnd = false;
    	this.isStart = false;
    	this.isDefeat = false;
    }

    public Place(int id, String name,String description, boolean isEnd, boolean isStart, boolean isDefeat) {
    	this.id = id;
    	this.name = name;
    	this.monster = null;
    	this.description = description;
    	this.isEnd = isEnd;
    	this.isStart = isStart;
    	this.isDefeat = isDefeat;
    }
    
    public Place(int id, String name, Monster monster,String description, boolean isEnd, boolean isStart, boolean isDefeat) {
    	this.id = id;
    	this.name = name;
    	if (monster == null) {
    		this.monster = null;
    	}
    	else {
    		this.monster = new Monster();
    	}
    	this.description = description;
    	this.isEnd = isEnd;
    	this.isStart = isStart;
    	this.isDefeat = isDefeat;
    }
    
    
    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Monster getMonster() {
		return monster;
	}

	public void setMonster(Monster monster) {
		this.monster = monster;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isEnd() {
		return isEnd;
	}

	public void setEnd(boolean isEnd) {
		this.isEnd = isEnd;
	}

	public boolean isStart() {
		return isStart;
	}

	public void setStart(boolean isStart) {
		this.isStart = isStart;
	}

	public boolean isDefeat() {
		return isDefeat;
	}

	public void setDefeat(boolean isDefeat) {
		this.isDefeat = isDefeat;
	}

	/**
     * @return
     */
    public List<Place> getAdjacentsPlace() {
        // TODO implement here
        return null;
    }

    /**
     * @return
     */
    public HashMap<Path, Place> getPlaths() {
        // TODO implement here
        return null;
    }

}
