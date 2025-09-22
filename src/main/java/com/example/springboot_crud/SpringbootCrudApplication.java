package com.example.springboot_crud;

import java.util.Date;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.springboot_crud.dao.Studentdao;
import com.example.springboot_crud.pojo.Student;



@SpringBootApplication
public class SpringbootCrudApplication {

	public static void main(String[] args) {
		ApplicationContext container = SpringApplication.run(SpringbootCrudApplication.class, args);

		Studentdao dao = container.getBean(Studentdao.class);

		// insert single record
		dao.insert("Susruthi", 230510500, new Date(), "CSE");

		// insert 10 records
		for (int i = 0; i < 10; i++) {
			dao.insert("name " + i, (long) (230510500 + i), new Date(), "CSE");
		}

		// Retrieve and print record
		List<Student> data = dao.find();
		System.out.println();

		for (int i = 0; i < data.size(); i++) {
			System.out.print(data.get(i).getId() + " | ");
			System.out.print(data.get(i).getName() + " | ");
			System.out.print(data.get(i).getEnrollment_no() + " | ");
			System.out.print(data.get(i).getDob() + " | ");
			System.out.print(data.get(i).getDepartment() + "\n");
		}
		System.out.println();

		// update 1st record
		if (!data.isEmpty()) {
			Student s = data.getFirst(); // Java 21 method
			s.setDepartment("AIML");
			dao.update(s);

			// print the updated row}
			s = dao.find(s.getId());
			System.out.print("\nupdated details : \n" + s.getId() + " | ");
			System.out.print(s.getName() + " | ");
			System.out.print(s.getEnrollment_no() + " | ");
			System.out.print(s.getDob() + " | ");
			System.out.print(s.getDepartment() + "\n");
		} else {
			System.out.println("No students found in DB.");
		}

		// delete last row
		if (!data.isEmpty()) {
			Student s = data.getLast();
			System.out.println("\nDeleted Record details : ");
			System.out.print(s.getId() + " | ");
			System.out.print(s.getName() + " | ");
			System.out.print(s.getEnrollment_no() + " | ");
			System.out.print(s.getDob() + " | ");
			System.out.print(s.getDepartment() + "\n");

			dao.remove(s);
		}

	}

}
