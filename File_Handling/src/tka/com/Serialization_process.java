package tka.com;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;

public class Serialization_process {

	public static void main(String[] args) throws IOException {
		
		Student std = new Student( 123, "Krushna", 21, 85.5, 'A',101,
                25000.0,
                "Pune",
                "Male",
                "BCA",
                "University of Mysore",
                "krushna@gmail.com",
                true,
                "Computer Science"
        );
		
		FileOutputStream file = new FileOutputStream("C:/Users/DELL/Desktop/Htmle/StudentData.txt");
		ObjectOutput obj = new ObjectOutputStream(file);
		
		
		obj.writeObject(std);
		System.out.println("file generet successfully...!");
		obj.close();
		file.close();
		

	}
}
