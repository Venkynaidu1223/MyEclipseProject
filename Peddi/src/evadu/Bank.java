package evadu;

public class Bank implements Interface1{
	public void balance(int amount) {
		System.out.println("your balance is " +amount);
		// TODO Auto-generated method stub
		
	}

	public void withdraw(int amount,int withd ) {
		// TODO Auto-generated method stub
		if(amount>withd)
		{
			amount=amount-withd;
			System.out.println("your balance is " +amount);
		}
		else
		{
			System.out.println("insuffiencent balance");
		}
		
	}
	public void credit(int amount,int cred) {
		// TODO Auto-generated method stub
		amount=amount+cred;
		System.out.println("your balance is " +amount);
	}

}
