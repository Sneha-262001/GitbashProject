package Example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

public class ReadDataFromJson {
@Test
public void readData() throws FileNotFoundException, IOException, ParseException {
	
	JSONParser parser=new JSONParser();
	Object obj = parser.parse(new FileReader(".\\src\\test\\resources\\CommonData.json"));
	JSONObject jobj=(JSONObject)obj;
	System.out.println(jobj.get("browser"));
}
}
