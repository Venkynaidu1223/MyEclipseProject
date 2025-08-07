package evadu;
import java.util.Scanner;
abstract class Venky
{
	abstract void run();
	abstract void sleep();
}
class Dog extends Venky
{
	void run()
	{
		System.out.println("running");
	}
	void sleep()
	{
		System.out.println("sleeping");
	}
	
}
public class Abstract11 {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog d=new Dog();
		d.run();
		d.sleep();

	}

}
