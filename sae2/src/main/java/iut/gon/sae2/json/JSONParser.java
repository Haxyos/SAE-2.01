package iut.gon.sae2.json;

public class JSONParser {

	private String toParse;
	private int i;

	public JSONParser(String toParse) {
		this.toParse = toParse.replaceAll("\\s+(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", ""); // REGEX A MODIFIER !!!!
		this.i = 0;
	}

	public JSONObject parse() {
		JSONObject jo = parseObject();
		return jo;
	}

	public JSONObject parseObject() {
		i++;
		JSONObject jo = new JSONObject();
		char c = toParse.charAt(i);
		while (c != '}') {
			
			if (c != ',') {
				
				c = toParse.charAt(i);
				String key = parseString();
				System.out.println(key);
				i++;
				Object o = parseValue();
				System.out.println(o);
				jo.put(key, o);
			}
			c = toParse.charAt(i);
			if(c == ',') {
				i++;
			}
			if(c == ']') {
				i++;
				c = toParse.charAt(i);
			}
			
		}

		return jo;
	}

	public Object parseValue() {
		Object obj = null;
		char c = toParse.charAt(i);
		if (c == '"') {
			return obj = (Object) parseString();
		} else if (c == 't' || c == 'f') {
			return obj = (Object) parseBoolean();
		} else if (c == '{') {
			return obj = (Object) parseObject();
		} else if (c == '[') {
			return obj = (Object) parseArray();
		}
		else if(c == 'n') {
			return obj = (Object) parseNull();
		}
		else {
			return obj = (Object) parseNumber();
		}
	}

	public String parseString() {
		String s = "";
		char c = toParse.charAt(++i);
		
		while(c != '"') {
			s+=c;
			c = toParse.charAt(++i);
		}
		i++;
		return s;
	}

	public boolean parseBoolean() {
		boolean b = false;
		if(this.toParse.charAt(i) == 't') {
			b = true;
		}
		while(this.toParse.charAt(i) != 'e') {
			i++;
		}
		i++;
		return b;
	}
	
	public JSONArray parseArray() {
		JSONArray ja = new JSONArray();
		char c = this.toParse.charAt(++i);
		while(c != ']') {
			ja.add(parseObject());
			i++;
			if(this.toParse.charAt(i) == ']') {
				break;
			}
			 c = this.toParse.charAt(++i);
		}
		return ja;
	}
	
	public Number parseNumber() {
		Number n = null;
		String txt = "";
		
		char c = this.toParse.charAt(i);
		while(c != ',' && c != '}') {
			txt += c;
			i++;
			c = this.toParse.charAt(i);
			
		}
		if(toParse.charAt(i+1) == '}') {
			i++;
		}
		n = Float.parseFloat(txt);
		return n;
	}
	
	public Object parseNull() {
		i+=4;
		return null;
	}
	
	public static void main(String args[]) {
		String s = "{"
				+ "    \"world\": \"Sylvarant\","
				+ "    \"places\": ["
				+ "      {"
				+ "        \"id\": 100, "
				+ "        \"name\": \"Iselia\", "
				+ "        \"description\": \"Un village paisible où les aventuriers commencent leur voyage.\","
				+ "        \"start\": true, "
				+ "        \"end\": false, "
				+ "        \"defeat\": false, "
				+ "        \"monster\": null "
				+ "      }, "
				+ "      { "
				+ "        \"id\": 200, "
				+ "        \"name\": \"Temple de Martel\", "
				+ "        \"description\": \"Un lieu sacré dédié à la déesse Martel.\", "
				+ "        \"start\": false, "
				+ "        \"end\": false, "
				+ "        \"defeat\":  false, "
				+ "        \"monster\": { "
				+ "          \"name\": \"Martel\", "
				+ "          \"HP\": 150, "
				+ "          \"Armor\": 500, "
				+ "          \"Attack\": 300 "
				+ "        } "
				+ "      }, "
				+ "      { "
				+ "        \"id\": 300, "
				+ "        \"name\": \"Triet\", "
				+ "        \"description\": \"Une petite oasis dans le désert, réputée pour son marché animé.\", "
				+ "        \"start\": false, "
				+ "        \"end\": false, "
				+ "        \"defeat\":  false, "
				+ "        \"monster\": null "
				+ "      }]}";
		JSONParser p = new JSONParser(s);
		JSONObject jo = p.parse();
		System.out.println(jo);
	}
	

}