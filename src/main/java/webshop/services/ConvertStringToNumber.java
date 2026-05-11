package webshop.services;

public class ConvertStringToNumber {

	
	public static boolean convert(String string) {
		
		try {
						
			Double.parseDouble(string.trim());
			return true;
		} 
		  catch (NumberFormatException exc) {
			
			return false;
		}
	}
}
