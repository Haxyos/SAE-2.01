package iut.gon.sae2.json;

import java.util.HashMap;

public class JSONObject {
	
	private HashMap<String, Object> data;
	
	public JSONObject() {
		this.data = new HashMap<String, Object>();
	}
	
	public void put(String k, Object obj) {
		this.data.put(k, obj);
	}
	
	public String getString(String s) {
		Object obj = this.data.get(s);
		if(!(obj instanceof String)){
			throw new ClassCastException("L'element avec la clé " + s + " n'est pas de type String");
		}
		return (String) obj;
		
	}
	
	public Number getNumber(String s) {
		Object obj = this.data.get(s);
		if(!(obj instanceof Number)){
			throw new ClassCastException("L'element avec la clé " + s + " n'est pas de type Number");
		}
		return (Number) obj;
	}
	
	public boolean getBoolean(String s) {
		Object obj = this.data.get(s);
		Boolean b;
		try {
			b = (boolean) obj;
		}
		catch(ClassCastException e) {
			throw new ClassCastException("L'element avec la clé " + s + " n'est pas de type boolean");
		}
		return b;
	}
	
	public JSONObject getJSONObject(String s) {
		Object obj = this.data.get(s);
		if(!(obj instanceof JSONObject)){
			throw new ClassCastException("L'element avec la clé " + s + " n'est pas de type JSONObject");
		}
		return (JSONObject) obj;
	}
	
	public JSONArray getJSONArray(String s) {
		Object obj = this.data.get(s);
		if(!(obj instanceof JSONArray)){
			throw new ClassCastException("L'element avec la clé " + s + " n'est pas de type JSONArray");
		}
		return (JSONArray) obj;
	}
	
	@Override
	public String toString() {
		String s = "";
		for(String k : this.data.keySet()) {
			s += k + " ";
			Object obj = this.data.get(k);
			s+= obj.toString() + ",";
			
			
		}
		return s;
	}


	public void parse() {
	}
}