
/*
 A inheritance which contain only one super class and multiple sub class and all subclass is 
 directly extended from super class  is called hierarchical inheritance 
 */

class A
{
	void input()
	{
		System.out.println("what is your name");
	}
}
class B extends A
{
	void show()
	{
		System.out.println("My name is nayan: ");

	}
}
class C extends A
{
	void disp()
	{
		System.out.println("My sir name is rathod : ");

	}
}


public class Hierarchical_inheritance {

	public static void main(String[] args) {
		 B b=new B();
		 C c=new C();
		 b.input(); b.show();
		 c.input(); c.disp();
	}

}
