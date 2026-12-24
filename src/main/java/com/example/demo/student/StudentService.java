package com.example.demo.student;

import com.example.demo.common.ConflictException;
import com.example.demo.common.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository students;

    public StudentService(StudentRepository students) {
        this.students = students;
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return students.findAll().stream().map(StudentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        return StudentResponse.from(get(id));
    }

    public StudentResponse create(StudentRequest r) {
        if (students.existsByStudentNumber(r.studentNumber())) {
            throw new ConflictException("Bu öğrenci numarası zaten kayıtlı: " + r.studentNumber());
        }
        return StudentResponse.from(students.save(new Student(r.studentNumber(), r.firstName(), r.lastName(), r.email())));
    }

    public StudentResponse update(Long id, StudentRequest r) {
        Student student = get(id);
        if (students.existsByStudentNumberAndIdNot(r.studentNumber(), id)) {
            throw new ConflictException("Bu öğrenci numarası zaten kayıtlı: " + r.studentNumber());
        }
        student.update(r.studentNumber(), r.firstName(), r.lastName(), r.email());
        return StudentResponse.from(student);
    }

    public void delete(Long id) {
        students.delete(get(id));
    }

    private Student get(Long id) {
        return students.findById(id).orElseThrow(() -> new NotFoundException("Öğrenci bulunamadı: " + id));
    }
}
