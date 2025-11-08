package com.example.springDataJPA;

import com.example.springDataJPA.model.Student;
import com.example.springDataJPA.repo.StudentRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import javax.swing.text.html.Option;
import java.util.Optional;

@SpringBootApplication
public class SpringDataJpaApplication {
	public static void main(String[] args) {
      ApplicationContext context =  SpringApplication.run(SpringDataJpaApplication.class, args);
      Student s1 = context.getBean(Student.class);
      Student s2 = context.getBean(Student.class);
      Student s3 = context.getBean(Student.class);

      s1.setRollNo(1);
      s1.setName("student 1");
      s1.setAge(20);

      s2.setRollNo(2);
      s2.setName("student 2");
      s2.setAge(21);

      s3.setRollNo(3);
      s3.setName("student 3");
      s3.setAge(22);

      StudentRepo repo = context.getBean(StudentRepo.class);
//      repo.save(s1);
//      repo.save(s2);
//      repo.save(s3);

      //get all the students
      System.out.println(repo.findAll());

      //find by id
      System.out.println("find by id : " + repo.findById(2));

      Optional<Student> s = repo.findById(104);
      System.out.println(s.orElse(new Student()));

      //find using JPL
        System.out.println("student by name is  " + repo.findByName("student 1"));
        System.out.println("Student by Age is " + repo.findByAgeGreaterThan(20));

        //update and delete
        repo.save(s2); // first fires select and then uodate.
        repo.delete(s1);

	}
}
