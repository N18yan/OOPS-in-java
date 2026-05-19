/*
1. Abstract class - if a class contain atleast one abstract method called abstract class
2. we cant create object for abstract class
3. it contain both abstract and non-abstract method
4. whenever the action is common but implementation are defferent then we should use abstract method
 
 */

abstract class Animal
{
	void legs()   //action
	{
		System.out.println("Animal has 4 legs");    // implementation

	}
	
	abstract void sound();
	abstract void eat();
}

class Dog extends Animal
{
	@Override
	void sound()        //action
	{
		System.out.println("Dog has sound like bow bow ......");   // implementation

	}
	void eat()    //action
	{
		System.out.println("Dog eat meal :");    // implementation

	}	
}
class Cow extends Animal
{
	@Override
	void sound()
	{
		System.out.println("Cow has sound like Ooooooo Oooooo ......");   // implementation


	}
	void eat()
	{
		System.out.println("Cow eat grass :");

	}	
	
}
public class abstract_class {

	public static void main(String[] args) {
		Dog d=new Dog();
		Cow c=new Cow();
		
		d.sound();  d.eat();  d.legs();
		c.sound();  c.eat();  d.legs();
		
	}

}
