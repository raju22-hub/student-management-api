package com.training.student.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.training.student.entity.Student;
import com.training.student.repository.StudentRepository;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student student) {
        student.setId(null); // the database chooses the ID
        return repository.save(student);
    }

    public List<Student> getAll() {
        return repository.findAll();
    }

    public Student getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student update(Long id, Student details) {
        getById(id); // fails if the student is missing
        details.setId(id);
        return repository.save(details);
    }

    public void delete(Long id) {
        repository.delete(getById(id));
    }
}