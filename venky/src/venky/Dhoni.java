package venky;
import java.util.*;
public class Dhoni {

	void  charan() {
		HashMap<String,String> d=new HashMap<String,String>();
		d.put("Csk", "Rutu");
		d.put("LSG", "Pant");
		d.put("Srh","Cummins");
		System.out.println("return all team names with captain " + d );
		d.put("Csk", "Dhoni");
		d.put("Rcb", null);
		System.out.println("return all team names with captain " + d );
		d.remove("remove th one element " + d.remove("Rcb"));
		System.out.println("return all team names with captain " + d);
		System.out.println(" total number of teams " + d.size());
		System.out.println("teams names" + d.keySet());
		System.out.println("captain names" +d.values());
		// TODO Auto-generated constructor stub
	}

}
