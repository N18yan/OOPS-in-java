
// this keyword refers to the current object inside a method or constructor
/*
 whenever the name of instance variable and the local variable both are same and our runtime envoirnment 
 JVM get confused that which one is local variable and which one is instance variable , to avoid this problem we should use "this" keyword
 
 we can call the constructor without creating object by using "this" keyword
 
 */


// public class this_keyword {

// 	void show()
// 	{
// 		System.out.println(this);

// 	}
// 	public static void main(String[] args) {
		
// 		this_keyword r=new this_keyword();
// 		System.out.println(r);
// 		r.show();
// 	}

// }



// public class this_keyword {
// 	int a ;
// 	this_keyword(int a )
// 	{
// 		this.a=a;         // if we do not use this keyword here then result will be 0 as 0 is default value for int 
// 	}                     //if we do not use this keyword java compiler will confused which is local varible and which is instance variable  
// 	void show()           // this keyword refer to the instance variable
// 	{
// 		System.out.println(a);
// 	}
// 	public static void main(String[] args) {
		
// 		this_keyword r=new this_keyword(100);
// 		r.show();
// 	}

// }

/*
 3. It is also use when we want to call the default constructor of its own class
*/

//public class this_keyword{
//	
//	this_keyword()
//	{
//		System.out.println("learn codding");
//	}
//	this_keyword(int a)
//	{
//		this();                  // we have to use () parenthesis follow by this keyword when we call default constructor in parameterized constructor
//		System.out.println(a);
//
//	}
//	
//	public static void main(String [] args) {
//		this_keyword r=new this_keyword(100);
//
//	}
//}

/*
4. It is also use when we want to call the default constructor of its own class
*/

// public class this_keyword{
	
// 	this_keyword()
// 	{
// 		this(100);
// 		System.out.println("learn codding");
// 	}
// 	this_keyword(int a)
// 	{
// 		System.out.println(a);

// 	}
	
// 	public static void main(String [] args) {
// 		this_keyword r=new this_keyword(); // default constructor object 

// 	}
// }
