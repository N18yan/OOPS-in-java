/* 
 * Super keyword refer to the object of super class 
 it is used when we want to call the super class variable, method and the constructor through the subclass object
 note:--
 1. whenever the super class and sub class variable and method name both are same then it can be used only
 
 2. to avoid the confusion between super class and sub class variable and method that have same name we should use super keyword
 
*/

// class A {
//     int a = 10;
// }

// class B extends A {
//     int a = 20;

//     void show() {
//         System.out.println(a);
//         System.out.println(super.a);
//     }
// }

// public class SSuper {
//     public static void main(String[] args) {
//         B r = new B();
//         r.show();
//     }
// }



class A
{
	void show()
	{
		System.out.println("Hello viewers :");

	}
	
}
class B extends A
{
	void show()
	{
		super.show();
		System.out.println("Hello Learner :");  

	}
	
}
public class super_keyword {
	public static void main(String[] args) {
  
		B r = new B();
		r.show();     
	}
}




//class A
//{
//	A()
//	{
//		System.out.println("Hello viewers :");
//
//	}
//	
//}
//class B extends A
//{
//	B()
//	{
//		// super()            // for the default constructor java compiler automatically called super 
//		System.out.println("Hello Learner :");  
//
//	}
//	
//}
//public class super_keyword {
//	public static void main(String[] args) {
//   
//		B r = new B();
//		    
//	}
//}



// class A {
//    A(int a) {   // parameterized constructor
//        System.out.println("Hello viewers: " + a);
//    }
// }

// class B extends A {
//    B() {
//        super(100);   // calling parent class constructor
//        System.out.println("Hello Learner:");
//    }
// }

// public class super_keyword {
//    public static void main(String[] args) {
//        B r = new B();
//    }
// }