package org.example.kiemtras6.repository;

import org.example.kiemtras6.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean deleteStudentById(Long id);
}
