package org.example.kiemtras6.service;

import org.example.kiemtras6.model.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IStudentService {
    Page<Student> getAllStudent(Pageable pageable);
    Optional<Student> getOne(long id);
    Student save(Student student);
    boolean delete(Long id);
    Optional<Student> patch(Student student);
    Optional<Student> putStudent(Student student);
}
