package list;
import java.util.ArrayList;
public class ArrayList_EnhancedForLoop {
	public static void main(String[] args) {
		ArrayList<String> obj = new ArrayList<String>();
		obj.add("Selenium Webdriver");
		obj.add("QTP");
		obj.add("Postman");
		obj.add("JMeter");	
		obj.add("Appium");
		int ListSize = obj.size();
		for (String name : obj) {
			System.out.println("Elements are: " + name);
		}
	}
}
