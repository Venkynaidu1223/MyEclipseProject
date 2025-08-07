package ef;

import java.util.Scanner;
class pawan{
	private String name;
	private int age;
	public String getName(String Name) {
		return Name+"hai bro";
	}
	public void setName(String Name)
	{
		this.name=Name;
	}
	public int getAge(int age) {
		return age+6;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
}
public class sanjay {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		String e=s.nextLine();
		int v=s.nextInt();
		pawan p=new pawan();
		p.getName(e);
		p.setName(e);

		p.getAge(v);
		p.setAge(v);
		System.out.println(p.getName(e));
		System.out.println(p.getAge(v));
		

	}

}
