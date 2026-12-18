package tka.com;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization_process {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		  FileInputStream file = new FileInputStream(
		            "C:/Users/DELL/Desktop/Htmle/StudentData.txt"
		        );
		  
		  ObjectInputStream obj = new ObjectInputStream(file);
		  
		  Student s = (Student) obj.readObject();
		  
		  System.out.println(s.id + " " + s.name + " "+ s.age + " " + s.percentage + " " + s.grade + " "
				  + s.rollNo + " " + s.fess + " " + s.city + " " + s.gender + " " + s.course + " " + s.college + " "
				  + s.email + " " + s.isPass + " " + s.department);
		  
		  obj.close();
		  file.close();
	}
}
