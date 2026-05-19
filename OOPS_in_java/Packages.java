


/*
    A package arrange number of classes interfaces and sub-package of
    same type into a particular group
    
     Note :- package is nothing but folder in windows.
     
     Type : - 1. Pre-defined : a package which is already defined by java developer 
    	ex :- java.lang, java.util, java.io, java.applet, java.awt, java.net, java.sql
    	
    	2. User defined :- a package which is defined by user while coding for personal use
    		ex :- package P1, package add, package myPack
    		
    Aceess modifier :- access modifier difines a data member is accesseble or not
    
    access modifier are :- 1. private, 2. default, 3. protected, 4. public	
    
    Advantages :- 1. Reusibility of code, 2. Security, 3. Fast Searching, 4. naming conflecting, 5. Hiding
    
    Disadvantage :- we cant pass parameter to package
    
 */

// User defined package : which are created by java programmer or user forr their own use called user defined package.
// syntax :- package package_name ;

 /*
    Rule:-
    1. package statement must be first line of the program
    2. the way of compilation of these classes would be different
    ex - java c (space)   -d  .  class_name.java
    
    Member accessibility
    
  */

//package nayan;   Private method 

//class A 
//{
//	private void show()
//	{
//		System.out.println("learn codding :");
//	}
//	
//	public static void main(String [] args) {
//		
//		A r=new A();
//		r.show();
//	}
//}     // we can aceess private member only within same class



//
//class A 
//{
//	private void show()	{
//		System.out.println("learn codding :");
//	}
//	
//} 
//class B 
//{
//	public static void main(String [] args) {
//		
//		A r=new A();
//		r.show();
//	}   // cant access private member in different class
//	
//}



//package nayan;   //Default member  // same pacage different  class defualt member is accessible
//
//class A 
//{
//	 void show()
//	{
//		System.out.println("learn codding :");
//	}
//}
//class B 
//	{
//	 public static void main(String [] args) {
//	 		
//	 	A r=new A();
//	 	r.show();
//	 }  
// }  


//package nayan;   //Protected member  // same package differnt class protected member is accessible (protected means we must use inheritance concept by using extends keyword)
//
//class A          // we can access protected member in other package also for this we must make super class method public
//{                // and we have to import package to to othe package ex. import nayan.A
//	 protected void show()
//	{
//		System.out.println("learn codding :");
//	}
//}
//class B extends A
//	{
//	 public static void main(String [] args) {
//	 		
//	 	B r=new B();
//	 	r.show();
//	 }  
// }


package nayan;   //Public member  // accessible anywhere
class A          
{               
	 protected void show()
	{
		System.out.println("learn codding :");
	}
}
class B extends A
	{
	 public static void main(String [] args) {
	 		
	 	B r=new B();
	 	r.show();
	 }  
 }
