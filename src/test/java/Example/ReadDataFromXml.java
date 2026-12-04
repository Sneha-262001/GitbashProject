package Example;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromXml {
@Test
public void readData(XmlTest test) {
	String browser = test.getParameter("browser");
	System.out.println(browser);
}
}
