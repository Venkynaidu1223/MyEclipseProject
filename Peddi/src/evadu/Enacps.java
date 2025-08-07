package evadu;
import java.util.Scanner;
class Rhoni
{
	private int num;
	private String name;
	public int getAge()
	{
		return num;
	}
	public void setAge(int num)
	{
		this.num=num;
	}
	public String  getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	
	
}

public class Enacps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int age=s.nextInt();
		String name=s.next();
		Rhoni d=new Rhoni();
		d.setAge(age);
		System.out.print(d.getAge());
		d.setName(name);
		System.out.print(d.getName());

	}

}
