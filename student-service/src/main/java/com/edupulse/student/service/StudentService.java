
package com.edupulse.student.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.edupulse.student.entity.Student;
import com.edupulse.student.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Add student
    public Student addStudent(Student student) {
        return repository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Student not found"));
    }

    // Update student
    public Student updateStudent(Long id, Student student) {

        Student oldStudent = getStudentById(id);

        oldStudent.setName(student.getName());
        oldStudent.setStudentClass(student.getStudentClass());
        oldStudent.setSection(student.getSection());

        return repository.save(oldStudent);
    }

    // Delete student
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
}
