package ef;
import java.util.Scanner;
class Venky{
	void add(int a ,int b)
	{
		System.out.println(a+b);
	}
	

	void add(String a ,String b)
	{
		System.out.println(a+b);
	}
}
public class Charan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner v=new Scanner(System.in);
		String s=v.nextLine();
		int r=v.nextInt();
		Venky e=new Venky();
		int ed=v.nextInt();
		String w=v.next();
		String x=v.next();
		e.add(r,ed);
		e.add(w, x);
	}

}
