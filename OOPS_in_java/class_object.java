
// Class is a virtual part in java which doe'nt take any space in memory it is virtual.
// Class is a group of element which having same properties and behavior
// class is virtual and object is real
// object is a real part of program which takes a space in memory
// and by using object we access the property and behavior of class.


public class class_object {
	int age = 23;
	int waight = 54;                 // these three are property
	String colour = "Light";
	
	void eat()
	{
		System.out.println("i am eating");
	
	}
	void run()
	{
		System.out.println("i am running");     // these three are behavior
	
	}
	void read()
	{
		System.out.println("i am reading");
	
	}
	public static void main(String[] args) {
		class_object c=new class_object();
		System.out.println(c.age);
		System.out.println(c.waight);
		System.out.println(c.colour);
		c.eat();
		c.run();
		c.read();

	}

}
