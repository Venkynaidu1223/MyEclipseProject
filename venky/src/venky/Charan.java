package venky;
import java.util.Scanner;
public class Charan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s =new Scanner(System.in);
		System.out.println("enter the number of testcases");
		int r=s.nextInt();
		int sum=0;
		int odd=0;
		for(int i=0;i<r;i++) {
		
		if(i%2==0)
		{
			System.out.println("even");
		}
		else
		{
			System.out.println("odd");
			
		}
		}

	}
}
