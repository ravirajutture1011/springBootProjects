package com.example.springJDBC;

import com.example.springJDBC.model.Student;
import com.example.springJDBC.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
       ApplicationContext context =  SpringApplication.run(SpringJdbcApplication.class, args);
        Student s1 = context.getBean(Student.class);
        s1.setRollNo(103);
        s1.setName("raviraj 3");
        s1.setAge(22);

        StudentService service  = context.getBean(StudentService.class);
        service.addStudent(s1);

        List<Student> studentList = service.getAllStudents();
        System.out.println("Student List : " + studentList);

	}

}
