package iut.gon.sae2.json;

import java.util.ArrayList;

public class JSONArray {
	
	private ArrayList<Object> data;
	
	public JSONArray() {
		this.data = new ArrayList<Object>();
	}
	
	public void add(Object obj) {
		this.data.add(obj);
	}
	
	public String getString(int i) {
		Object obj = this.data.get(i);
		if(!(obj instanceof String)){
			throw new ClassCastException("L'element d'indice " + i + " n'est pas de type String");
		}
		return (String) obj;
		
	}
	
	public Number getNumber(int i) {
		Object obj = this.data.get(i);
		if(!(obj instanceof Number)){
			throw new ClassCastException("L'element d'indice " + i + " n'est pas de type Number");
		}
		return (Number) obj;
	}
	
	public boolean getBoolean(int i) {
		Object obj = this.data.get(i);
		Boolean b;
		try {
			b = (boolean) obj;
		}
		catch(ClassCastException e) {
			throw new ClassCastException("L'element d'indice " + i + " n'est pas de type boolean");
		}
		return b;
	}
	
	public JSONObject getJSONObject(int i) {
		Object obj = this.data.get(i);
		if(!(obj instanceof JSONObject)){
			throw new ClassCastException("L'element d'indice " + i + " n'est pas de type JSONObject");
		}
		return (JSONObject) obj;
	}
	
	public JSONArray getJSONArray(int i) {
		Object obj = this.data.get(i);
		if(!(obj instanceof JSONArray)){
			throw new ClassCastException("L'element d'indice " + i + " n'est pas de type JSONArray");
		}
		return (JSONArray) obj;
	}
	
	public int size() {
	    return this.data.size();
	}
	
}
