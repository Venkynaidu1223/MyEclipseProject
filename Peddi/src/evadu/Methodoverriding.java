package evadu;
import java.util.Scanner;
class Og
{
	void run(int n)
	{
		System.out.println("og is releasing on" + n);
	}
	void age(int n)
	{
		System.out.println("my age is" + n);
	}
}
class Hhvm extends Og
{
	void run(int n)
	{
		System.out.println("hhvm is releasing on  " + n);
	}
	void age(int n)
	{
		System.out.println("my age is  " + n);
	}
}
public class Methodoverriding {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		Hhvm h=new Hhvm();
		int r=s.nextInt();
		int v=s.nextInt();
		h.run(r);
		h.age(v);

	}

}
