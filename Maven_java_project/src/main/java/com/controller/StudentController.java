package com.controller;
import java.util.Scanner;

import com.pojo.Student;
//import com.pojo.Student;
import com.service.StudentService;

public class StudentController {
	
	Scanner sc = new Scanner(System.in);

    StudentService ss = new StudentService();
    
    //// 1. Insert 
	public void insertData() throws Exception {


		System.out.println("Enter ur ID");
		int id = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter ur name");
		String name = sc.nextLine();

		System.out.println("Enter ur city");
		String city = sc.nextLine();

		Student std = new Student(id, name, city);

		
		ss.insertData(std);
		System.out.println(std);

	}
	
	//// 2. get

	public void getData() throws Exception {
		ss.getData();
	}
	
	/// delete 
	
	public void deletedata() throws Exception {
		System.out.println("Enter your Id");
		int id = sc.nextInt();
		ss.deleteData(id);
	}
    
    
    // 4. Update
    public void updateData() throws Exception {

        System.out.println("Enter your Id");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your Name");
        String name = sc.nextLine();

        System.out.println("Enter your City");
        String city = sc.nextLine();

        Student std = new Student();

        std.setId(id);
        std.setName(name);
        std.setCity(city);

        ss.updateData(std);
    }

	
	
	
	public static void main(String[] args) throws Exception {
		StudentController sc = new StudentController();
		sc.insertData();
	}
}