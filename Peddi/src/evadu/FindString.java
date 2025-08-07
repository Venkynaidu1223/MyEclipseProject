package evadu;
import java.util.*;
public class FindString {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		String v="Venky12345567 not going to school";
		String r1="\\d+";
		String e=v.replaceAll(r1," ");
		System.out.println(e);
		

	}

}
	