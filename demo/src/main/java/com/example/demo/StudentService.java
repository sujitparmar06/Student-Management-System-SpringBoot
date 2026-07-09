package com.example.demo;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.StudentDTO;
import com.example.demo.Student;
import com.example.demo.StudentRepository;

import org.springframework.data.domain.Sort;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;


@Service
public class StudentService{

    @Autowired
    private StudentRepository repository;

    @Autowired
    private ModelMapper mapper;

    public Student saveStudent(Student student)
    {
        return repository.save(student);
    }

    public StudentDTO getStudentsById(int id)
    {
        Student student=repository.findById(id).orElseThrow(()-> new StudentNotFoundException("StudentNot Found"));

        return mapper.map(student,StudentDTO.class);
    }

    public List<Student> getAllStudents()
    {
        return repository.findAll();
    }

    public String deleteById(int id)
    {
        Student exisiting=repository.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found"));

        repository.delete(exisiting);

        return "Student deleted successfully";
    }

    public Student updateStudentById(int id,Student student)
    {
        Student existing=repository.findById(id).orElseThrow(()->new StudentNotFoundException("Student Not Found"));

        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setCourse(student.getCourse());

        return repository.save(existing);
    }

    public List<Student> getByJPQL()
    {
        return repository.getStudentsByJPQL();
    }

    public List<Student> getByNATIVE()
    {
        return repository.getStudentsByNATIVE();
    }

    public List<Student> sortStudents()
    {
        return repository.findAll(Sort.by("name"));
    }

    public List<Student> sortStudentsDESC()
    {
        return repository.findAll(Sort.by("name").descending());
    }

    public Page<Student> pageStudents()
    {
        return repository.findAll(PageRequest.of(0,2));
    }
}