package evadu;
import java.util.regex.*;
import java.util.Scanner;
import java.util.*;
public class Regx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		String v=s.nextLine();
		String h=s.nextLine();
		
		

        if (Pattern.matches(v,h))
        		
         {
            System.out.println("matches");
        }
        else
        {
        	System.out.println("not matches");
        }

	
		

	}

}
