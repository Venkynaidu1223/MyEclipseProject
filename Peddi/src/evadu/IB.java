package evadu;
import java.util.Scanner;
public class IB {

	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		Bank b=new Bank();
		int amount=s.nextInt();
		int withd=s.nextInt();
		int cred=s.nextInt();
		b.credit(amount,cred);
		b.withdraw(amount,withd);
		

	}

}
