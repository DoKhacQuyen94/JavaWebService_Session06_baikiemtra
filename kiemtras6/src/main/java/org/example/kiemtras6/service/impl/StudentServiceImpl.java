package org.example.kiemtras6.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.kiemtras6.model.entity.Student;
import org.example.kiemtras6.repository.StudentRepository;
import org.example.kiemtras6.service.IStudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor

public class StudentServiceImpl implements IStudentService {
    private final StudentRepository studentRepository;
    @Override
    public Page<Student> getAllStudent(Pageable pageable) {
        return studentRepository.findAll(pageable);
    }

    @Override
    public Optional<Student> getOne(long id) {
        return studentRepository.findById(id);
    }

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public boolean delete(Long id) {
        return studentRepository.deleteStudentById(id);
    }

    @Override
    public Optional<Student> putStudent(Student student) {
        if (student.getId() == null) {
            return Optional.empty();
        }
        if (!studentRepository.existsById(student.getId())) {
            return Optional.empty();
        }
        Student updatedStudent = studentRepository.save(student);
        return Optional.of(updatedStudent);
    }
    @Override
    public Optional<Student> patch(Student student) {

        if (student.getId() == null) {
            return Optional.empty();
        }
        return studentRepository.findById(student.getId()).map(existingStudent -> {
            if (student.getFullName() != null && !student.getFullName().trim().isEmpty()) {
                existingStudent.setFullName(student.getFullName());
            }
            if (student.getEmail() != null && !student.getEmail().trim().isEmpty()) {
                existingStudent.setEmail(student.getEmail());
            }
            if (student.getGpa() != null) {
                existingStudent.setGpa(student.getGpa());
            }
            return studentRepository.save(existingStudent);
        });
    }
}
