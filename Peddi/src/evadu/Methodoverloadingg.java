package evadu;
import java.util.Scanner;
class Dhoni
{
	void add(int a, int b)
	{
		System.out.println(a+b);
	}
	void add(String a, String b)
	{
		System.out.println(a+b);
	}
}

public class Methodoverloadingg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		
		int a=s.nextInt();
		int b=s.nextInt();
		String c=s.next();
		String f=s.next();
		Dhoni d=new Dhoni();
		d.add(a, b);
		d.add(c, f);

	}

}
