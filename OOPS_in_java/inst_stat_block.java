// instance vs static block
// instance block will exicute before constructor

// public class inst_stat_block {
	
// 	inst_stat_block()
// 	{
// 		System.out.println("Default constructor....");

// 	}
// 	{       // instance block
// 		System.out.println("Learn codding....");
// 	}
// 	public static void main(String[] args) {
		
// 		inst_stat_block r=new inst_stat_block();
// 	}

// }


// public class inst_stat_block {
// 	int a = 10; static int b = 20;
// 	static{   // static block 
// 		System.out.println("Learning codding.....");
// //		System.out.println(a);  // we cannot access non-static variable in static block
// 		System.out.println(b);

// 	}
	
// 	public static void main(String [] args) {
// 		inst_stat_block r = new inst_stat_block();
// 	}
// }