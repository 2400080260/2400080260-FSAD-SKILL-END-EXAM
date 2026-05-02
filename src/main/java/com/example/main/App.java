package com.example.main;

import com.example.*;
import com.example.dao.StudentDao;
import com.example.entity.Student;
public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentDao dao=new StudentDao();
		System.out.println("INSERT");
		Student s1=new Student("revanth","revantheshwarv@gmail.com");
		int newId=dao.insertStudent(s1);
		System.out.println("New Item Inserted"+newId);
		Student s2=new Student("eshwar","eshwar86@gmail.com");
		int newId2=dao.insertStudent(s2);
		System.out.println("New Item Inserted"+newId2);
		
		System.out.println("---select by id----");
		Student fetchID=dao.getStudentById(newId);
		System.out.println("Fetched:"+fetchID);
		
		Student fetchID1=dao.getStudentById(newId2);
		System.out.println("Fetched:"+fetchID1);
		
		System.out.println("----Update By ID----");
		boolean updated=dao.UpdateStudentEmail(newId2, "revantheshwarv@gmail.com");
		System.out.println("Updated Record is "+updated);
		System.out.println("afterUpdated Record is "+dao.getStudentById(newId2));
		
		System.out.println("----Deleted by ID----");
		boolean deleted=dao.deleteStudent(newId2);
		System.out.println("Deleted Record is "+deleted);
		System.out.println("afterdeleted Record is "+dao.getStudentById(newId2));
	}

}
