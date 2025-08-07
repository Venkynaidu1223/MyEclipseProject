package evadu;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Numbermatch {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		String v=s.nextLine();
		String h="\\d+";
		
        if (v.matches(h))
        		
         {
            System.out.println("matches");
        }
        else
        {
        	System.out.println("not matches");
        }

	
		

	}


}
