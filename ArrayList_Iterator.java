package list;
import java.util.ArrayList;
import java.util.Iterator;
public class ArrayList_Iterator {
	public static void main(String[] args) {
		ArrayList<String> obj = new ArrayList<String>();
		obj.add("Selenium Webdriver");
		obj.add("QTP");
		obj.add("Postman");
		obj.add("JMeter");	
		obj.add("Appium");
		Iterator <String> itr = obj.iterator();
		while(itr.hasNext()) {
			String val = itr.next();
			System.out.println("ELEMENTS : " + val);
			
		}
	}
}
