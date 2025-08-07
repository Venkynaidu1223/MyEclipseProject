package dhoni;
import java.util.Scanner;
class Venky1
{
	private String ver ;
	private int ter;
	public void getSer(String ver)
	{
		this.ver=ver;
	}
	public String setSer(String ver)
	{
		return ver+"hello guru";
	}
	public void getAge(int ter)
	{
		this.ter=ter;
	}
	public int setAge(int ter)
	{
		return ter+76;
	}
}
public class Werd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		String vs=s.nextLine();
		int v=s.nextInt();
		Venky1 ve=new Venky1();
		ve.getSer(vs);
		System.out.println(ve.setSer(vs));
		ve.getAge(v);
		System.out.println(ve.setAge(v));

	}

}
