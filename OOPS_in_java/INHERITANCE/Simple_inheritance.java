
/*
 Inheritance - when we constuct  a new class from existing class in such a way that the new class access 
 all the features and properties of existing class called inheritance
 
 Note :-
 1. in java "extends" keyword is used to perform inheritance
 2. It provide program reusability
 3. we cant access private members of class throw inheritance
 4. a sub class contains all the features of super class so we should create an object for sub class
 5. method overriding only possible through inheritance
 */


/*
 1. = simple / single inheritance - is the type of inheritance which contain only one super class and one sub class
 is called simple inheritance 
 */

// package INHERITANCE;

// public class Simple_inheritance {
    
// }


class students
{
	int roll, marks;
	String Name;
	
	void input()
	{
		System.out.println("Enter roll marks and Name of student :");
	}
}

public class Simple_inheritance extends students{

	void disp()
	{
		int roll = 10 ; int marks = 88;
		String Name = "nayan";
		
		System.out.println(roll+" "+marks+" "+Name);

	}
	public static void main(String[] args) {
		Simple_inheritance i=new Simple_inheritance();
		
						i.input();
						i.disp();
						
						
	}

}

// pravate method or variable(data member) cannot be accessible in sub class