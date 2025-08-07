package guru;
import java.util.*;
class red
{
	private String name;
	public void setName(String newname)
	{
		this.name=newname;
	}
	public  String getName(String name) {
		return name;
	}
	
}

public class charan {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		red r=new red();
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		r.setName(str);
		String str1=r.getName(str);
		System.out.println(str);

	}

}
