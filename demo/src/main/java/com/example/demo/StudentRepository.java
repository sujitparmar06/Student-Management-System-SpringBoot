package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Student;
import org.springframework.data.jpa.repository.Query;
import java.util.List;


public interface StudentRepository extends JpaRepository<Student,Integer> {
    
    @Query("SELECT s FROM Student s")
    List<Student> getStudentsByJPQL();

    @Query(value="SELECT * FROM student",nativeQuery=true)
    List<Student> getStudentsByNATIVE();
}
