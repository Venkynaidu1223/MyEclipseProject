package sam;
import java.util.ArrayList;
import java.util.Scanner;
public class Exceptiond {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		ArrayList<Integer> l=new ArrayList<Integer>();
		int r=s.nextInt();
		for(int i=0;i<r;i++)
		{
			int f=s.nextInt();
			l.add(f);
		}
		System.out.println(l);
		try
		{
		for(int j=0;j<r+1;j++)
		{
			
			System.out.println(l.get(j));
		}
		}
		catch (Exception e)
		{
			System.out.println("enter correct length");
		}
		

	}

}
