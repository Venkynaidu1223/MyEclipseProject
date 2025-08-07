package dhoni;
import java.util.Scanner;
class Animal
{
	 void bark(String name)
	{
		System.out.println(name +"boo booo");
	}
}
class Dog extends Animal
{
     
	 void bark(String name)
	{
		 super.bark(name);
		 System.out.println( name+ " gellloooooo");
		 
	
	}
}
class Cat extends Dog
{
     
	 void bark(String name )
	{
		 super.bark(name);
		 System.out.println(name+" chalooo");
	
	}
}
public class pawan {

	public static void main(String args[])
	{
		
		Scanner s=new Scanner(System.in);
		String v=s.nextLine();
		Cat c=new Cat();
		c.bark(v);
	}

}
