package api.utilities;

import java.util.ResourceBundle;

public class DataProperties {

	
	public static ResourceBundle getData()
	{
		ResourceBundle rb = ResourceBundle.getBundle("config");
		
		return rb;
	}
}
