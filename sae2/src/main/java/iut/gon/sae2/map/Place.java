package iut.gon.sae2.map;

import java.util.*;
import iut.gon.sae2.*;
import iut.gon.sae2.Exception.UnknownPlaceException;
import iut.gon.sae2.entity.Monster;

/**
 * Classe représentant un lieu dans le monde.
 */
public class Place {

    private int id; // Identifiant unique du lieu
    private String name; // Nom du lieu
    private Monster monster; // Monstre présent dans le lieu (peut être null)
    private String description; // Description du lieu
    private boolean isEnd; // Indique si le lieu est une fin
    private boolean isStart; // Indique si le lieu est un point de départ
    private boolean isDefeat; // Indique si le lieu est une défaite
    private World world; // Monde auquel appartient le lieu

    /**
     * Constructeur par défaut.
     * @param w Le monde auquel appartient le lieu.
     */
    
    public Place(World w) {
    	this.id = 0;
    	this.name = "";
    	this.monster = null;
    	this.description = "";
    	this.isEnd = false;
    	this.isStart = false;
    	this.isDefeat = false;
    	this.world = w;
    }

    public World getWorld() {
		return world;
	}

	public void setWorld(World world) {
		this.world = world;
	}

	public Place(int id, String name,String description, boolean isEnd, boolean isStart, boolean isDefeat, World world) {
    	this.id = id;
    	this.name = name;
    	this.monster = null;
    	this.description = description;
    	this.isEnd = isEnd;
    	this.isStart = isStart;
    	this.isDefeat = isDefeat;
    	this.world = world;
    }
    
    public Place(int id, String name, Monster monster,String description, boolean isEnd, boolean isStart, boolean isDefeat) {
    	this.id = id;
    	this.name = name;
    	if (monster == null) {
    		this.monster = null;
    	}
    	else {
    		this.monster = monster;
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

	@Override
	public String toString() {
		return ""+this.id;
	}

    /**
     * Récupère les lieux adjacents à ce lieu.
     * @return Une liste des lieux adjacents.
     */
    public List<Place> getAdjacentsPlace() {
    	ArrayList<Place> listePlaceAdj = new ArrayList<Place>();
    	HashMap<Path, Place> mapPlace = world.cache.get(this);
    	for (Path key : mapPlace.keySet()) {
    		listePlaceAdj.add(mapPlace.get(key));
    	}
    	return listePlaceAdj;
    }

    /**
     * Récupère les chemins associés à ce lieu.
     * @return Une map des chemins et des lieux adjacents.
     */
    public HashMap<Path, Place> getPaths() {
    	HashMap<Path, Place> chemin = world.cache.get(this);
        return chemin;
    }

    /**
     * Ajoute un chemin entre ce lieu et un autre lieu.
     * @param destination Le lieu de destination.
     * @param distance La distance entre les deux lieux.
     */
    public void addPath(Place destination, int distance) {
        Path path = new Path(this, destination, distance);
        if (this.world != null) {
            this.world.addPath(path);
        }
    }

}
