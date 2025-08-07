package guru;
import java.util.*;
abstract class Animal {
    abstract void sound();
    }
    
     // Only method declaration}

class Dog extends Animal {
    void sound() {
    	 //d=d+10;
    	 System.out.println("hgjhff ");}
    
    void ready()
    {
    	System.out.println("ready");
    }

	
    }



public class gill {
    public static void main(String[] args) {
        Animal a = new Dog();
        Dog d = new Dog();
        Scanner s=new Scanner(System.in);
        int r=s.nextInt();
        a.sound(r);
        d.sound(r);
        d.ready();// Output: Dog barks
    }
}
