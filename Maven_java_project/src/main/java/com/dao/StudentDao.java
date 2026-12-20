package com.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import com.pojo.Student;

public class StudentDao {

	//// insert data
	
	public void insertData(Student std) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/student",
				"root",
				"Krushna@12345"
		);
		
		PreparedStatement ps = c.prepareStatement("insert into student(id,name,city)values(?,?,?)");
		ps.setInt(1, std.getId());
		ps.setString(2, std.getName());
		ps.setString(3, std.getCity());
		int checked = ps.executeUpdate();
		if (checked > 0) {
			System.out.println("Inserted ... !");
		} else {
			System.out.println("Fail ");
		}
//		c.commit();
		c.close();
	}

	/// getData data 
	public void getData() throws Exception {
	 
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/student",
				"root",
				"Krushna@12345"
		);
		
		PreparedStatement ps = c.prepareStatement(
				"select * from student"
		);
		
		ResultSet rs = ps.executeQuery();
		
		while(rs.next()) {
			System.out.println("Id : " + rs.getInt("id"));
			System.out.println("Name: " + rs.getString("name"));
            System.out.println("City: " + rs.getString("city"));
		}
		
		c.close();
		
	}
	
	//// delete data

	public void deleteData(int id) throws Exception{
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection (
		       "jdbc:mysql://localhost:3306/student",
		       "root",
		       "Krushna@12345"
		);
		
		PreparedStatement ps = c.prepareStatement(
				"delete from student where id = ?"
		);
		
		ps.setInt(1, id);
		
		int checked = ps.executeUpdate();
		if(checked > 0) {
		   System.out.println("Delete.....");
		} else {
			System.out.println("Stduent Not found!");
		}
		ps.close();
		
		c.close();
		
	}

	
	
	public void updateData(Student std) throws Exception {
		
		Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/student",
            "root",
            "Krushna@12345"
        );

        PreparedStatement ps = c.prepareStatement(
            "update student set name=?, city=? where id=?"
        );

        ps.setString(1, std.getName());
        ps.setString(2, std.getCity());
        ps.setInt(3, std.getId());

        int checked = ps.executeUpdate();

        if (checked > 0) {
            System.out.println("Updated ... !");
        } else {
            System.out.println("Student Not Found!");
        }

        c.close();
    }
		
	}
