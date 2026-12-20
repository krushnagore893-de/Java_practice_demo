package com.service;
import com.dao.StudentDao;
import com.pojo.Student;

public class StudentService {
	
	//// insert data
	public void insertData(Student std) throws Exception {
		StudentDao ss = new StudentDao();
		ss.insertData(std);
	}
	
	/// get data
	
	public void getData() throws Exception {
		StudentDao ss = new StudentDao();
		ss.getData();
	}
	
	
	/// delete data
	
	  public void deleteData(int id) throws Exception {

	        StudentDao ss = new StudentDao();
	        ss.deleteData(id);
	    }

	
	public void updateData(Student std) throws Exception {
		StudentDao ss = new StudentDao();
		ss.updateData(std);
	}
	
}