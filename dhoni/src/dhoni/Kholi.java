package dhoni;
import java.util.Scanner;
class  Ram{
	private String x;
	public void getName(String x)
	{
	   System.out.println(x);
		
	}
	public void setName(String x)
	{
			this.x=x;
	}
	
}

public class Kholi {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		Ram r=new Ram();
		String str=s.nextLine();
		r.setName(str);
		r.getName(str);

	}

}
