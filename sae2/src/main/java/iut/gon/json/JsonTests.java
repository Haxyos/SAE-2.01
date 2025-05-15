package iut.gon.json;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;


public class JsonTests {

	@Test
	public void testJSONArray() {
		
		JSONArray jsonArr = new JSONArray();
		jsonArr.add("test");
		jsonArr.add(1);
		assertThrows(ClassCastException.class, () -> jsonArr.getString(1));
		assertEquals(jsonArr.getString(0), "test");
	}
	
	@Test
	public void testJSONObject() {
		
		JSONObject jsonObj = new JSONObject();
		jsonObj.put("elt", "test");
		jsonObj.put("elmt", 12);
		assertThrows(ClassCastException.class, () -> jsonObj.getString("elmt"));
		assertEquals(jsonObj.getString("elt"), "test");
	}
	
	
	
	
	
	
	
	

}
