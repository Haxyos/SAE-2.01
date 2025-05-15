package iut.gon.sae2.map;



public class UnknownPlaceException extends Exception{
	/**
	 * 
	 */
	private static final long serialVersionUID = -8371940219393028991L;
	public UnknownPlaceException() {
		super();
	}
	public String toString() {
		return "La place n'est pas présente dans le monde";
		
	}
}
