package list;
import java.util.ArrayList;
public class ArrayListDemo {
	public static void main(String[] args) {
		ArrayList<String> obj = new ArrayList<String>();
		obj.add("Selenium Webdriver");
		obj.add("QTP");
		obj.add("Postman");
		obj.add("JMeter");	
		obj.add("Appium");
		
		String output = obj.get(2);
		System.out.println("The output is: " + output);
		System.out.println("===========================");
		System.out.println("Elements are: " + obj);	
	}
}
