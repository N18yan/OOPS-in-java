
// whenever we pass object reference to the constructor then it is called copy constructor
// copy constructor yek object ki value ko dusre object mai copy karta hai

class A
{
	int a; String b;
	A()
	{
		a = 100; b = "nayan";
		System.out.println(a+" "+b);
	}
	A(A ref)
	{
		a=ref.a;
		b=ref.b;
		System.out.println(a+" "+b);

	}
}
public class Constructor_copy {

	public static void main(String[] args) {

			A r=new A();
			A r2=new A(r);

	}

}
