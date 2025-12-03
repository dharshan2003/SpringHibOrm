package com.example.springhiborm;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.springhiborm.entity.Student;
import com.example.springhiborm.service.StudentService;

public class App {
    // Controller -- entry point
    public static void main(String[] args) {
        // Use try-with-resources to auto-close context and avoid resource leak
        try (ClassPathXmlApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml")) {

            StudentService service = ctx.getBean(StudentService.class);

            service.create(new Student("Niti", "niti@gmail.com", "Python"));
            service.create(new Student("Jatin", "jatin@gmail.com", "MySql"));

            System.out.println("___________All Student Data ________");
            System.out.println("All Students list : " + service.list());

            System.out.println("___________Student based on ID ________");
            Student s = service.get(1L);
            System.out.println("Student with id 1 : " + s);

        } // ctx is automatically closed here
    }
}
