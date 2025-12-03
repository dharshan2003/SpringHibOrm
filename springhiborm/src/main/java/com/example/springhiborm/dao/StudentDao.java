package com.example.springhiborm.dao;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.springhiborm.entity.Student;

@Repository
public class StudentDao {

    @Autowired
    private SessionFactory sessionFactory;

    // Save a student
    public void save(Student s) {
        sessionFactory.getCurrentSession().persist(s);
    }

    // Find a student by ID
    public Student findById(Long id) {
        return sessionFactory.getCurrentSession().get(Student.class, id);
    }

    // Find all students (Hibernate 5.x+ recommended)
    public List<Student> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Student", Student.class) // Type-safe HQL
                .getResultList();
    }

    

}
