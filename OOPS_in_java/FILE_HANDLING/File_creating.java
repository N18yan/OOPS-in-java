


/*
  File handling defines how we can read and write data on file.
  java IO package contaions all the classes through which we can perform all input 
  and output  operation in the file.
  
  
  Stream :- stream is a sequence of data on the basis of java.io package all the classes devided into two stream.
  1. byte stream, 2 character stream 
  
  File handling classes :-
  
  1. File
  2. FileReader.
  3. Filewriter.
  4. FileInputStream
  5. FileOutputStream
  6. BufferedInputStream
  7. BufferedOutputStream
  
  Operation on file
  
  1. Create file    2. read  3. get file information  4. write
  
 */


// Creating a file

import java.io.*;

public class File_creating {

    public static void main(String[] args) {

        File f = new File("C:\\Users\\Lenovo\\OneDrive\\Desktop\\LC.txt");

        try {
            if (f.createNewFile()) {
                System.out.println("File successfully created");
            } else {
                System.out.println("File already exists");
            }
        } catch (IOException i) {
            System.out.println("Exception handled: " + i);
        }
    }
}

