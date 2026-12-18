package tka.com;

import java.io.Serializable;

public class Student implements Serializable {

	int id;
	String name;
	int age;
	double percentage;
	char grade;
	int rollNo;
	double fess;
	String city;
	String gender;
	String course;
	String college;
	String email;
	String department;
	boolean isPass;

	public Student(int id, String name, int age, double percentage, char grade, int rollNo, double fess, String city,
			String gender, String course, String college, String email, boolean isPass, String department) {
		
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.percentage = percentage;
		this.grade = grade;
		this.rollNo = rollNo;
		this.fess = fess;
		this.city = city;
		this.gender = gender;
		this.course = course;
		this.college = college;
		this.email = email;
		this.isPass = isPass;
		this.department = department;

	}

}
