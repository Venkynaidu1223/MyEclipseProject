package dhoni;
import java.util.Scanner;
class charan{
	private int v;
	private int r;
	public void setVan(int v) {
	this.v=v+5;
	}
	public int  getVan(int v)
	{
		return v+5;
	}
	public void setRan(int r) {
		this.r=r+15;
		}
	public int  getRan(int r)
		{
			return r+15;
		}
	
}

public class ashok {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int v=s.nextInt();
		int r=s.nextInt();
		charan c=new charan();
		c.setVan(v);
		System.out.println(c.getVan(v));
		c.setRan(r);
		System.out.println(c.getRan(r));

	}

}
