
//constructor is a special type of method whose name is same as class name.
//1.main purpose of constructor is to initialize the object
//2. Every java class has constructor (default constructor)
//3. constructor is automatically called at the time of object creation
//4. constructor never content a return type including void

/*
 * syntax :-
 * 
 class class_name
 {
 	class class_name()
 	{
 	
 	}
 }
 */
 
//****** new = keyword is used to allocate the memory


//there are four type of constructor 

//4. Private constructor
//3. copy_Consturctor
//2. Parameterized constructor 

//1. Default Constructor = A constructor which does not have any parameter is called default constructor


 class a{
	
		int a; String b; boolean c;
		
		a()    // Default constructor
		{
			a = 10; b = "nayan"; c = true;
		}
		
		void disp()
		{
			System.out.println(a+" "+b+" "+c);
		}
}
public class Constructor_default
{
		public static void main(String[] args) {
        a r = new a();       // r is reference variable
        r.disp();
 }
}