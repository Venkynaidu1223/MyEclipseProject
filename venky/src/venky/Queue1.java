package venky;
import java.util.*;
public class Queue1 {

	void charan() {
		// TODO Auto-generated constructor stub
	Queue<Integer> q=new LinkedList<>();
	System.out.println("nothing is there bro, add something " +q.peek());//return  front of queue with ,if it empty return null
	System.out.println("nothing is there bro, add something " + q.poll());//if it is empty returns null valueS
	// if it is empty throws exceptionS if it is empty
	q.add(10);
	q.add(12);// add the element rear end
	q.add(15);
	System.out.println("prints whole queue " +q);
	System.out.println("prints size of the q " +q.size());
	System.out.println("prints  of the q "+q.remove()); // if it is empty throws exception or else it 
	System.out.println("returns the front element" +q.peek());//return  front of queue with ,if it empty return null
	System.out.println(q.poll());//if it is empty returns null value
	q.add(7);
	System.out.println("prints whole queue " +q);
	}


	}


