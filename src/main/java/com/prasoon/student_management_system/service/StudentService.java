package com.prasoon.student_management_system.service;

import com.prasoon.student_management_system.entity.Student;
import com.prasoon.student_management_system.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student updatedStudent) {

        Student student = repository.findById(id).orElse(null);

        if(student != null) {
            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setCourse(updatedStudent.getCourse());

            return repository.save(student);
        }

        return null;
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

}




