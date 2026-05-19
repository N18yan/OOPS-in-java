

// 2. = Multilevel inheritance :- in it we have only one super class and multiple sub class called multilevel inheritance
// in simple terms multilevel inheritance is a subclass inherit from a class which is already inherit from athor class

class A
{
	int a, b, c;
	void add()
	{
		a=10; b=20;
		c = a+b;
		System.out.println("addition of two number is " +c);
	}
	void sub()
	{
		a=10; b=20;
		c = a-b;
		System.out.println("substraction  of two number is " +c);
	}
}
class B extends A
{
	int a, b, c;
	void mul()
	{
		a=10; b=20;
		c = a*b;
		System.out.println("Multiplication of two number is " +c);
	}
	void div()
	{
		a=10; b=20;
		c = a/b;
		System.out.println("Division  of two number is " +c);
	}
}
class C extends B
{
	int a, b, c;
	void mod()
	{
		a=10; b=20;
		c = a%b;
		System.out.println("Reminder of two number is " +c);
	}
	
}

public class Multilevel_inheritance {

	public static void main(String[] args) {
		
		C r=new C();
		r.add(); r.sub();
		r.mul(); r.div();
		r.mod();
		
	}

}
