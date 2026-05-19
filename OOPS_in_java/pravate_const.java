
// in java it is possible to write a constructor as a private but according to the rule we cant access
// private members outside of class

// we cant access private constructor by creaing an object in other class we must create a object in same class to access it shows in below code

public class pravate_const {
	
	int a; double b; String c;
	private pravate_const()
	{
		a = 100; b = 55.5; c = "nayan" ;
		System.out.println(a+" "+b+" "+c);
	}

	public static void main(String[] args) {
		pravate_const ref=new pravate_const();
	}

}
