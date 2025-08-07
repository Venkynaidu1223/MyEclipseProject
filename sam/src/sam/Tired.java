package sam;

import java.util.regex.Pattern;

public class Tired {
	 void   matcher(String r)
	 {
		 if(r.matches("\\d+"))
		 {
			 System.out.println("only numbers");
			
		 }
		 else if (r.matches("^[a-zA-Z]+$"))
		 {
			 System.out.println("only characters");
			 
		 }
		 else 
		 {
			 System.out.println("out of box");
		 }
	 }

	 
		
	}

