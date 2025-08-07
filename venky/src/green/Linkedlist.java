package green;
import java.util.LinkedList;
import java.util.Scanner;
public class Linkedlist {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<Integer> l=new LinkedList<Integer>();
		LinkedList<Integer> r=new LinkedList<Integer>();
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int c=0;
		int x;
		int j=0;
		for(int i=0;i<n;i++)
		{
			x=s.nextInt();
			l.add(x);
		}
		while((j)<n)
		{
			if(l.get(j)%2==0)
			{
				r.add(l.get(j));
			}
			j=j+1;
		}
		System.out.println(r);
		l.remove(2);
		
		System.out.println(l);
		System.out.println(l.size());

	}

}
