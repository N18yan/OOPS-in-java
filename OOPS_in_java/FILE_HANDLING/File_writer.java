
// File Writer


import java.io.*;

public class File_writer {

	public static void main(String[] args) {

		try {
			FileWriter f=new FileWriter("C:\\Users\\Lenovo\\OneDrive\\Desktop\\LC.txt");
			
			try {
				f.write("Java Programming is the best Language..!");
			}
			finally {
				f.close();
			}
			System.out.println("succesfully Wrote in file :");

		}
		catch(IOException i){
			System.out.println(i);

		}
   }
}

