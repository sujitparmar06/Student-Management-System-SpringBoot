package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.demo.StudentDTO;
import com.example.demo.StudentService;
import com.example.demo.Student;

import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/students")
public class StudentController{

    @Autowired
    private StudentService service;

    @PostMapping("/add")
    public Student saveStudent(@Valid @RequestBody Student student)
    {
        return service.saveStudent(student);
    }

    @GetMapping("/{id}")
    public StudentDTO getStudentsById(@PathVariable int id)
    {
        return service.getStudentsById(id);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents()
    {
        return service.getAllStudents();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable int id)
    {
        service.deleteById(id);
        return "Student deleted successfully";
    }

    @PutMapping("/update/{id}")
    public Student updateStudentById(@PathVariable int id,@RequestBody Student student)
    {
        return service.updateStudentById(id,student);
    }

    @GetMapping("/jpql")
    public List<Student> getByJPQL()
    {
        return service.getByJPQL();
    }

    @GetMapping("/native")
    public List<Student> getByNATIVE()
    {
        return service.getByNATIVE();
    }

    @GetMapping("/sort")
    public List<Student> sortStudents()
    {
        return service.sortStudents();
    }

    @GetMapping("/sortdesc")
    public List<Student> sortStudentsDESC()
    {
        return service.sortStudentsDESC();
    }

    @GetMapping("/page")
    public Page<Student> pageStudents()
    {
        return service.pageStudents();
    }
}