/*
polymorphism is a greek workd which meaning is "same object having defferent behaviour
poly = many, morphism = form

there are two type of polymorphism 
1. compile time polymorphism / static polymorphism = early binding
2. Run time polymorphism     / dynamic polymorphism = late binding
*/

/*
 1. = Compile time polymorphism 
 = A polymorphism which is exist at the time of compilation is called compile time or early binding or static polymorphism 
 
 we perform compile time polymorphism through Method overloading 
 
 Method overloading = whenever a class contain more than one method with same name and different type of parameter is called method overloading 
 */
//class A
//{
//	void add()
//	{
//		int a=10, b=20; 
//		int c;
//		c=a+b;
//		System.out.print("addition is "+ c);
//	}
//	void add(int x, int y)
//	{
//		int c;
//		c=x+y;
//		System.out.print("addition is "+ c);
//	}
//	void add(int x, double y)
//	{
//		int c;
//		c=x+y;
//		System.out.print("addition is "+ c);
//	}
//}

//public class Polymorphism {
//
//	void add()
//	{
//		int a=10, b=20; 
//		int c;
//		c=a+b;
//		System.out.println("addition is "+ c);
//	}
//	void add(int x, int y)
//	{
//		int c;
//		c=x+y;
//		System.out.println("addition is "+ c);
//	}
//	void add(int x, double y)
//	{
//		double c;
//		c=x+y;
//		System.out.println("addition is "+ c);
//	}
//	public static void main(String[] args) {
//		Polymorphism p=new Polymorphism();
//		p.add(); p.add(100,200); p.add(100, 10.50);
//
//	}
//
//}


/*
 2. Runtime polymorphism = a polymorphism which exist at the time of execution of program is called runtime polymorphism
 
  we perform compile time polymorphism through Method overriding
  
  Method Overriding = whenever we writing  method in super and sub classes in such a way that method name and parameter 
  must be same called method overriding 
  
  we cannot perform method overriding without inheritance

*/

class Shape
{
	void draw()
	{
		System.out.println("cannot say shape type");
	}
}
class Square extends Shape
{
	@Override        // we used @Override keyword just above the override method alwase 
	void draw()
	{
		System.out.println("Square shape");

	}
}
public class Polymorphism 
{
public static void main(String[] args) {

//    Shape r=new Square();
//	Square r=new Square();
	Shape r=new Shape();
	r.draw();
 }
}
